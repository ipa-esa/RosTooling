package de.fraunhofer.ipa.rossystem.generator

import de.fraunhofer.ipa.ros.plugin.model.PluginBases
import de.fraunhofer.ipa.rossystem.scoping.RosSystemScopeProvider
import java.util.ArrayList
import java.util.LinkedHashSet
import java.util.List
import java.util.HashSet
import java.util.Set
import ros.Artifact
import ros.Node
import ros.Package
import ros.Parameter
import ros.ParameterAnyType
import ros.ParameterArrayType
import ros.ParameterBase64Type
import ros.ParameterBooleanType
import ros.ParameterDateType
import ros.ParameterDoubleType
import ros.ParameterIntegerType
import ros.ParameterListType
import ros.ParameterValue
import system.LaunchArgument
import ros.ParameterStringType
import ros.ParameterString
import ros.Plugin
import ros.PluginSlot
import ros.PluginSlotValueFormat
import ros.impl.AmentPackageImpl
import system.Process
import system.RosParameter
import ros.impl.ParameterBooleanImpl
import ros.impl.ParameterDoubleImpl
import ros.impl.ParameterIntegerImpl
import ros.impl.ParameterSequenceImpl
import ros.impl.ParameterStringImpl
import ros.impl.ParameterStructImpl
import ros.impl.ParameterStructMemberImpl
import system.RosNode
import system.SubSystem
import system.System
import system.RosInterface
import system.RosSystemConnection
import system.RosPublisherReference
import system.RosServiceServerReference
import system.RosActionServerReference
import system.RosSubscriberReference
import system.RosServiceClientReference
import system.RosActionClientReference
import org.eclipse.emf.ecore.EObject
import java.util.Arrays

class GeneratorHelpers {

    boolean PackageSet

    AmentPackageImpl package_impl
    List<CharSequence> PkgsList
    ArrayList<String> RepoList

    String Pkg
    RosNode node
    String[] FromFileInfo
    Boolean os_import

    String ros1_bridge_name
    String ros1_bridge_type
    List<EObject> Ros1Ports


    def void init_pkg(){
        PackageSet=false
    }

    /**
     * File name (without directory) of the ROS 2 parameter file of a node. A node in a namespace gets
     * {@code <namespace>_<name>.yaml} so that same-named nodes in different namespaces do not collide;
     * the writer and the launch file both use this, so they always agree.
     */
    def String parameterFileName(RosNode component) {
        val ns = removeLeadingSlash(component.namespace)
        return (if (ns.nullOrEmpty) "" else ns.replace("/", "_") + "_") + component.name + ".yaml"
    }

    /**
     * Top key of the node in its ROS 2 parameter file: the fully qualified node name. A bare name only
     * matches a node in the root namespace.
     */
    def String parameterFileNodeKey(RosNode component) {
        val ns = removeLeadingSlash(component.namespace)
        return if (ns.nullOrEmpty) component.name else "/" + ns + "/" + component.name
    }

    def boolean generate_yaml(RosNode component){
        var yaml_gen=false
        for(param:component.rosparameters){
            if(param.eContents.get(0).eClass.name.contains("ParameterStruct")){
                yaml_gen=true
            }
        }
        if(component.rosparameters.length>5){
            yaml_gen=true
        }
        return  yaml_gen
    }

    def boolean isStringParameter(RosParameter param) {
        if (param === null) {
            return false
        }
        if (param.from !== null && param.from.type !== null) {
            if (param.from.type instanceof ParameterStringType || param.from.type.eClass.name.contains("ParameterStringType")) {
                return true
            }
        }
        if (param.from !== null && param.from.value !== null) {
            if (param.from.value instanceof ParameterString || param.from.value instanceof ParameterStringImpl || param.from.value.eClass.name.contains("ParameterString")) {
                return true
            }
        }
        if (param.value !== null) {
            if (param.value instanceof ParameterString || param.value instanceof ParameterStringImpl || param.value.eClass.name.contains("ParameterString")) {
                return true
            }
        }
        return false
    }

    def boolean isSubstitutionValue(RosParameter param) {
        if (param === null || param.value === null) {
            return false
        }
        if (param.value instanceof ParameterString || param.value instanceof ParameterStringImpl || param.value.eClass.name.contains("ParameterString")) {
            val strVal = get_param_value(param.value, param.name)
            if (strVal !== null && strVal.contains("$(")) {
                return true
            }
        }
        return false
    }

    /**
     * The value a system parameter starts with: its {@code value:}, else the {@code default:} of its
     * type (a parameter that states only a default used to start empty).
     */
    def ParameterValue effectiveParameterValue(Parameter param) {
        if (param === null) {
            return null
        }
        if (param.value !== null) {
            return param.value
        }
        val t = param.type
        switch (t) {
            ParameterBooleanType: t.getDefault()
            ParameterIntegerType: t.getDefault()
            ParameterStringType: t.getDefault()
            ParameterDoubleType: t.getDefault()
            ParameterArrayType: t.getDefault()
            ParameterListType: t.getDefault()
            ParameterDateType: t.getDefault()
            ParameterBase64Type: t.getDefault()
            ParameterAnyType: t.getDefault()
            default: null
        }
    }

    def boolean isSubstitutionParameter(Parameter param) {
        val value = effectiveParameterValue(param)
        if (param === null || value === null) {
            return false
        }
        if (value instanceof ParameterString || value instanceof ParameterStringImpl || value.eClass.name.contains("ParameterString")) {
            val strVal = get_param_value(value, param.name)
            if (strVal !== null && strVal.contains("$(")) {
                return true
            }
        }
        return false
    }

    def boolean hasSubstitutionValues(System system) {
        for (component : getRos2Nodes(system)) {
            for (param : component.rosparameters) {
                if (isSubstitutionValue(param)) {
                    return true
                }
            }
        }
        if (system.parameter !== null) {
            for (param : system.parameter) {
                if (isSubstitutionParameter(param as Parameter)) {
                    return true
                }
            }
        }
        return false
    }

    def boolean hasSubstitutionParameters(RosNode node) {
        if (node === null || node.rosparameters === null) {
            return false
        }
        for (param : node.rosparameters) {
            if (isSubstitutionValue(param)) {
                return true
            }
        }
        return false
    }

    def String escapePythonString(String text) {
        if (text === null) {
            return ""
        }
        return text.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t")
    }

    def List<RosParameter> getUniqueLaunchParameters(System system) {
        val declaredNames = new HashSet<String>()
        if (system.parameter !== null) {
            for (p : system.parameter) {
                declaredNames.add((p as Parameter).name)
            }
        }
        val result = new ArrayList<RosParameter>()
        for (component : getRos2Nodes(system)) {
            if (!generate_yaml(component)) {
                for (param : component.rosparameters) {
                    if (!isSubstitutionValue(param) && !declaredNames.contains(param.name)) {
                        declaredNames.add(param.name)
                        result.add(param)
                    }
                }
            }
        }
        return result
    }

    def boolean YamlFileGenerated(System rossystem) {
        os_import=false
        for (component: getRos2Nodes(rossystem)){
            if (generate_yaml(component)){
                os_import=true
            }
        }
//        if (TopicBridgeGenerated(rossystem) || ServiceFromBridgeGenerated(rossystem) || ServiceToBridgeGenerated(rossystem)){
//            os_import=true
//        }
        return os_import
    }

    def <Components> getRos2Nodes (System rossystem) {
        val nodeList = new ArrayList<RosNode>
        if (!rossystem.components.nullOrEmpty){
            for (component: rossystem.components) {
                if (component.class.toString.contains("RosNode")){
                    if((component as RosNode).from.eContainer.eContainer.class.toString.contains("Ament")){
                        nodeList.add(component as RosNode)
                    }
                }
        }}
        return nodeList
    }

    def String toCamelCase(String str) {
        if (str === null || str.empty) return ""
        val parts = str.split("[_\\-/]")
        val result = new StringBuilder()
        for (part : parts) {
            if (!part.empty) {
                result.append(Character.toUpperCase(part.charAt(0)))
                if (part.length > 1) {
                    result.append(part.substring(1))
                }
            }
        }
        return result.toString()
    }

    def String getArtifactName(Node node) {
        if (node !== null && node.eContainer instanceof Artifact) {
            val art = node.eContainer as Artifact
            if (art.name !== null && !art.name.trim.empty) {
                return art.name.trim
            }
        }
        return if (node !== null && node.name !== null) node.name.trim else ""
    }

    def String getPluginName(RosNode node) {
        val pkg = (node.from.eContainer.eContainer as AmentPackageImpl).name.toLowerCase
        val artCamel = toCamelCase(getArtifactName(node.from))
        return pkg + "::" + artCamel + "Node"
    }

    def List<Process> getProcessesWithRos2Nodes(System rossystem) {
        val procList = new ArrayList<Process>
        if (rossystem.processes !== null && !rossystem.processes.empty) {
            for (proc : rossystem.processes) {
                if (!getProcessRos2Nodes(proc).empty) {
                    procList.add(proc)
                }
            }
        }
        return procList
    }

    def List<RosNode> getProcessRos2Nodes(Process proc) {
        val nodeList = new ArrayList<RosNode>
        if (proc.components !== null && !proc.components.empty) {
            for (component : proc.components) {
                if (component instanceof RosNode) {
                    val rosNode = component as RosNode
                    if (rosNode.from !== null && rosNode.from.eContainer !== null && rosNode.from.eContainer.eContainer !== null) {
                        if (rosNode.from.eContainer.eContainer.class.toString.contains("Ament")) {
                            nodeList.add(rosNode)
                        }
                    }
                }
            }
        }
        return nodeList
    }

    def List<RosNode> getComponentNodes(System rossystem) {
        val nodeList = new ArrayList<RosNode>
        for (proc : getProcessesWithRos2Nodes(rossystem)) {
            for (node : getProcessRos2Nodes(proc)) {
                if (!nodeList.contains(node)) {
                    nodeList.add(node)
                }
            }
        }
        return nodeList
    }

    def List<RosNode> getStandaloneRos2Nodes(System rossystem) {
        val standaloneList = new ArrayList<RosNode>
        val compNodes = getComponentNodes(rossystem)
        for (node : getRos2Nodes(rossystem)) {
            if (!compNodes.contains(node)) {
                standaloneList.add(node)
            }
        }
        return standaloneList
    }

    def boolean hasComponentContainers(System rossystem) {
        return !getProcessesWithRos2Nodes(rossystem).empty
    }

    def boolean hasStandaloneLifecycleNodes(System rossystem) {
        for (node : getStandaloneRos2Nodes(rossystem)) {
            if (node.from !== null && isLifecycleNode(node.from)) {
                return true
            }
        }
        return false
    }

    def boolean isLifecycleNode(Node node) {
        if (node === null) return false
        return node.isIsLifecycle
    }

    def <Components> getRos1Nodes (System rossystem) {
        val nodeList = new ArrayList<RosNode>
        if (!rossystem.components.nullOrEmpty){
            for (component: rossystem.components) {
                if (component.class.toString.contains("RosNode")){
                    if((component as RosNode).from.eContainer.eContainer.class.toString.contains("Catkin")){
                        nodeList.add(component as RosNode)
                    }
                }
        }}
        return nodeList
    }

    def <Systems> getSubsystems (System rossystem) {
            val subSystemsList = new ArrayList<System>
            for (component: rossystem.components) {
            if (component.class.toString.contains("SubSystem")){
                subSystemsList.add((component as SubSystem).system)
            }
        }
        return subSystemsList
    }

    /** True when an included fromFile: subsystem states launchArguments:. */
    def boolean hasLaunchArguments(System system) {
        return getSubsystems(system).exists[!fromFile.nullOrEmpty && !launchArguments.empty]
    }

    def boolean hasLaunchArgumentSubstitutions(System system) {
        return getSubsystems(system).exists[subsystem |
            !subsystem.fromFile.nullOrEmpty
                && getOwnLaunchArguments(system, subsystem).exists[value !== null && value.contains("$(")]
        ]
    }

    /**
     * The launchArguments: of an included subsystem that apply in this launch file. A parameter of the
     * including system with the same name that is forwarded to the subsystem takes their place.
     */
    def List<LaunchArgument> getOwnLaunchArguments(System system, System subsystem) {
        return subsystem.launchArguments.filter[argument |
            !(system.parameter.exists[(it as ros.Parameter).name == argument.name]
                && subsystem_references_parameter(subsystem, argument.name))
        ].toList
    }

    /** A launch argument value as Python: a string, or substitutions evaluated at launch time. */
    def String compile_launch_argument_value(LaunchArgument argument) {
        val value = argument.value ?: ""
        if (value.contains("$(")) {
            return "parse_substitution(\"" + escapePythonString(value) + "\")"
        }
        return "\"" + escapePythonString(value) + "\""
    }

    def boolean subsystem_references_parameter(System subsystem_system, String param_name) {
        if (subsystem_system !== null && subsystem_system.components !== null) {
            for (component : subsystem_system.components) {
                if (component instanceof RosNode) {
                    if ((component as RosNode).from !== null && (component as RosNode).from.parameter !== null) {
                        for (param : (component as RosNode).from.parameter) {
                            if (param.name.equals(param_name)) {
                                return true
                            }
                        }
                    }
                } else if (component instanceof SubSystem) {
                    if (subsystem_references_parameter((component as SubSystem).system, param_name)) {
                        return true
                    }
                }
            }
        }
        return false
    }

    def boolean has_matching_parameters(System system, System subsystem_system) {
        if (system.parameter !== null) {
            for (param : system.parameter) {
                if (subsystem_references_parameter(subsystem_system, (param as ros.Parameter).name)) {
                    return true
                }
            }
        }
        return false
    }

    def boolean TopicBridgeGenerated(System rossystem){
        for (connection: rossystem.connections){
            if (!getTopicBridgeInterfaces(connection as RosSystemConnection).get(0).empty){
                return true
            }
        }
        return false
    }

    def boolean ServiceFromBridgeGenerated(System rossystem){
        for (connection: rossystem.connections){
            if (!getServiceFromBridgeInterfaces(connection as RosSystemConnection).get(0).empty){
                return true
            }
        }
        return false
    }

    def boolean ServiceToBridgeGenerated(System rossystem){
        for (connection: rossystem.connections){
            if (!getServiceToBridgeInterfaces(connection as RosSystemConnection).get(0).empty){
                return true
            }
        }
        return false
    }

    def List<String> getTopicBridgeInterfaces(RosSystemConnection connection){
        val from_connection=(connection as RosSystemConnection).from
        val to_connection=(connection as RosSystemConnection).to
        ros1_bridge_name=""
        ros1_bridge_type=""
        if (from_connection.reference.eClass.name=='RosPublisherReference'){
            var bridge_interface = (from_connection.reference as RosPublisherReference).from
            if (bridge_interface.eContainer.eContainer.eContainer.eClass.toString.contains("CatkinPackage")){
                ros1_bridge_name=bridge_interface.name
                ros1_bridge_type=bridge_interface.message.fullname.replace("/","/msg/")
            }
        }
        if (to_connection.reference.eClass.name=='RosSubscriberReference'){
            val bridge_interface = (to_connection.reference as RosSubscriberReference).from
            if (bridge_interface.eContainer.eContainer.eContainer.eClass.toString.contains("CatkinPackage")){
                ros1_bridge_name=bridge_interface.name
                ros1_bridge_type=bridge_interface.message.fullname.replace("/","/msg/")
            }
        }
        return Arrays.asList(ros1_bridge_name, ros1_bridge_type);
    }

    def List<String> getServiceFromBridgeInterfaces(RosSystemConnection connection){
        val from_connection=(connection as RosSystemConnection).from
        ros1_bridge_name=""
        ros1_bridge_type=""
        if (from_connection.reference.eClass.name=='RosServiceServerReference'){
            val bridge_interface = (from_connection.reference as RosServiceServerReference).from
            if (bridge_interface.eContainer.eContainer.eContainer.eClass.toString.contains("CatkinPackage")){
                ros1_bridge_name=bridge_interface.name
                ros1_bridge_type=bridge_interface.service.fullname
            }
        }
        return Arrays.asList(ros1_bridge_name, ros1_bridge_type);
    }

    def List<String> getServiceToBridgeInterfaces(RosSystemConnection connection){
        val to_connection=(connection as RosSystemConnection).to
        ros1_bridge_name=""
        ros1_bridge_type=""
        if (to_connection.reference.eClass.name=='RosServiceClientReference'){
            val bridge_interface = (to_connection.reference as RosServiceClientReference).from
            if (bridge_interface.eContainer.eContainer.eContainer.eClass.toString.contains("CatkinPackage")){
                ros1_bridge_name=bridge_interface.name
                ros1_bridge_type=bridge_interface.service.fullname
            }
        }
        return Arrays.asList(ros1_bridge_name, ros1_bridge_type);
    }


    def boolean fromRos1Node(EObject bridge_interface){
        if (bridge_interface.eContainer.eContainer.eContainer.eClass.toString.contains("CatkinPackage")){
            Ros1Ports.add(bridge_interface)
            return true
        }
        return false
    }

    def  ArrayList<String> getAllRepos(System system) {
        RepoList = new ArrayList<String>()
        for (node : getRos2Nodes(system)){
            if (!((node.from.eContainer.eContainer as Package).fromGitRepo.nullOrEmpty)) {
                val repo=(node.from.eContainer.eContainer as Package).fromGitRepo
                if (repo.contains(":")){
                    if (repo.split(":",2).get(1).contains(":")){
                        RepoList.add(repo.split(":",3).get(0)+":"+repo.split(":",3).get(1)+" -b "+repo.split(":",3).get(2))
                    } else {
                        RepoList.add(repo)
                    }
                }
            }
        }
        if (!system.subsystems.nullOrEmpty){
           for (subsystem:system.subsystems) {
               RepoList.addAll(getAllRepos(subsystem))
               }
            }
        return RepoList;
    }

    def <String> getPkgsDependencies (System rossystem){
        PkgsList = new ArrayList()
        if (rossystem.fromFile.isNullOrEmpty) {
            for (component: getRos2Nodes(rossystem)){
                init_pkg()
                node = component as RosNode
                Pkg = node.compile_pkg.toString()
                if (!Pkg.nullOrEmpty && !PkgsList.contains(Pkg)){
                    PkgsList.add(Pkg)
                }
                for (pl : RosSystemScopeProvider.attachedPlugins(node)) {
                    val CharSequence plPkg = getPluginPackageName(pl)
                    if (plPkg !== null && plPkg.length > 0 && !PkgsList.contains(plPkg)) {
                        PkgsList.add(plPkg)
                    }
                }
           }
           for (component: getSubsystems(rossystem)){
               if (component.fromFile.isNullOrEmpty){
                  PkgsList.add(component.name)
               } else {
                   PkgsList.add(component.fromFile.split("/",2).get(0))
               }
           }
        }
        else {
            FromFileInfo = rossystem.fromFile.split("/",2);
            PkgsList.add(FromFileInfo.get(0))
        }

       return PkgsList;
    }

    def String compile_struct_str(ParameterValue value, String name) {
        var param_str = "";

        for (elem : (value.eContents)) {
            param_str+="\n  "
            param_str+=(elem as ParameterStructMemberImpl).name
            param_str+=": "
            param_str+=get_param_value((elem as ParameterStructMemberImpl).value,(elem as ParameterStructMemberImpl).name)
//            if ((elem as ParameterStructImpl).eContents.length > 0){
//                var member = ((elem as ParameterStructImpl).eContents.get(0) as ParameterStructMemberImpl);
//                val param_val = get_param_value(member.getValue(), name + "/" + member.getName());
//                if (param_val.startsWith("{")) {
//                    param_str += param_val;
//                } else {
//                    param_str += "{ \"" + name + "/" + member.getName() + "\" : " + param_val;
//                }}
//            elem_count--;
//            if (elem_count > 0){
//                param_str +=" },\n"
//            }
        }
        return param_str;
    }

    def String get_param_value(ParameterValue value, String name) {
        var param_val = "";
        if (value instanceof ParameterStringImpl) {
            param_val = (value as ParameterStringImpl).getValue();
        } else if (value instanceof ParameterIntegerImpl) {
            param_val = (value as ParameterIntegerImpl).getValue().toString;
        } else if (value instanceof ParameterDoubleImpl) {
            param_val = (value as ParameterDoubleImpl).getValue().toString;
        } else if (value instanceof ParameterBooleanImpl) {
            param_val = (value as ParameterBooleanImpl).isValue().toString;
        } else if (value instanceof ParameterSequenceImpl) {
            var elem_count = (value as ParameterSequenceImpl).eContents.length;
            if ((value as ParameterSequenceImpl).eContents.get(0) instanceof ParameterStructImpl) {
                param_val = compile_struct_str(value, name);
            } else {
                param_val += "[";
                for (elem : (value as ParameterSequenceImpl).eContents) {
                    param_val += get_param_value(elem as ParameterValue, name);
                    elem_count--;
                    if (elem_count > 0){
                        param_val +=", "
                    }
                }
                param_val += "]";
            }
        } else if (value instanceof ParameterStructImpl) {
            param_val+=compile_struct_str(value,name)
        }
        return param_val;
     }

    def compile_pkg(RosNode component)
'''«IF !(component.from===null)»«component.from.getPackage_node.name»«ENDIF»'''

//  def PackageImpl get_pkg(ComponentInterface component) {
//      if (component.fromRosNode!==null){
//          return getPackage_node(component.fromRosNode)
//      } else if(!component.rospublisher.empty){
//          return getPacakge_fromObject(component.rospublisher.get(0).publisher)
//      } else if (!component.rossubscriber.empty){
//          return getPacakge_fromObject(component.rossubscriber.get(0).subscriber)
//      } else if (!component.rosserviceclient.empty){
//          return getPacakge_fromObject(component.rosserviceclient.get(0).srvclient)
//      } else if (!component.rosserviceserver.empty){
//          return getPacakge_fromObject(component.rosserviceserver.get(0).srvserver)
//      } else if (!component.rosactionclient.empty){
//          return getPacakge_fromObject(component.rosactionclient.get(0).actclient)
//      } else if (!component.rosactionserver.empty){
//          return getPacakge_fromObject(component.rosactionserver.get(0).actserver)
//      } else if (!component.rosparameter.empty){
//          return getPacakge_fromObject(component.rosparameter.get(0).parameter)
//      }
//  }
//
//  def getPacakge_fromObject (EObject object){
//      package_impl = object.eContainer.eContainer.eContainer as PackageImpl;
//      return package_impl;
//  }
//
//  def getPackage_pub(Publisher publisher){
//      package_impl = publisher.eContainer.eContainer.eContainer as PackageImpl;
//      return package_impl;
//  }
//  def getPackage_sub(Subscriber subscriber){
//      package_impl = subscriber.eContainer.eContainer.eContainer as PackageImpl;
//      return package_impl;
//  }
//  def getPackage_srvserv(ServiceServer serviceserver){
//      package_impl = serviceserver.eContainer.eContainer.eContainer as PackageImpl;
//      return package_impl;
//  }
//  def getPackage_srvcli(ServiceClient serviceclient){
//      package_impl = serviceclient.eContainer.eContainer.eContainer as PackageImpl;
//      return package_impl;
//  }
//  def getPackage_actserver(ActionServer actionserver){
//      package_impl = actionserver.eContainer.eContainer.eContainer as PackageImpl;
//      return package_impl;
//  }
//  def getPackage_actclient(ActionClient actionclient){
//      package_impl = actionclient.eContainer.eContainer.eContainer as PackageImpl;
//      return package_impl;
//  }
//  def getPackage_rosparam (Parameter param){
//      package_impl = param.eContainer.eContainer.eContainer as PackageImpl;
//      return package_impl;
//  }
    def getPackage_node (Node node){
        package_impl = node.eContainer.eContainer as AmentPackageImpl;
        return package_impl;
    }

    static class SlotParamEntry {
        public val String paramName
        public val List<String> values
        public val boolean array

        new(String paramName, List<String> values, boolean array) {
            this.paramName = paramName
            this.values = values
            this.array = array
        }
    }

    def String getPluginPackageName(Plugin plugin) {
        if (plugin?.eContainer?.eContainer instanceof Package) {
            return (plugin.eContainer.eContainer as Package).name?.toLowerCase
        }
        return null
    }

    /**
     * Resolves auto-populated parameter entries for host {@link PluginSlot}s strictly from the
     * {@code .ros2}/{@code .rossystem} model:
     * <ul>
     *   <li>Each slot takes the plugins attached to it under {@code slots:}, or its {@code default:}.</li>
     *   <li>{@code format: class} (default) emits {@code pkg::Plugin}; {@code format: library}
     *       emits the owning {@link Artifact} name deduplicated in attachment order.</li>
     * </ul>
     *
     * <p>Known limits (out of scope for core slot emission):
     * <ul>
     *   <li>Plain upstream {@code TreeExecutionServer} expects {@code package_name/subfolder}
     *       entries in its {@code plugins} parameter, which users configure explicitly in
     *       {@code .rossystem} {@code parameters:}.</li>
     *   <li>Nav2-style nested {@code <name>.plugin} parameter maps are out of scope.</li>
     * </ul>
     */
    def List<SlotParamEntry> getSlotParameterEntries(RosNode component) {
        val result = new ArrayList<SlotParamEntry>()
        if (component === null || component.from === null || component.from.pluginSlots.empty) {
            return result
        }
        if (component.slots.forall[plugins.empty] && !component.from.pluginSlots.exists[defaultPlugin !== null]) {
            return result
        }

        val explicitParamNames = new HashSet<String>()
        if (component.rosparameters !== null) {
            for (rp : component.rosparameters) {
                if (rp.from !== null && rp.from.name !== null) {
                    explicitParamNames.add(rp.from.name)
                } else if (rp.name !== null) {
                    explicitParamNames.add(rp.name)
                }
            }
        }

        for (PluginSlot slot : component.from.pluginSlots) {
            val paramName = slot.parameter
            if (paramName !== null && !paramName.empty && !explicitParamNames.contains(paramName)) {
                val matchedSet = new LinkedHashSet<String>()
                for (attachment : component.slots.filter[it.slot === slot]) {
                    for (Plugin pl : attachment.plugins) {
                        if (!pl.eIsProxy) {
                            matchedSet.add(resolveSlotValueForPlugin(pl, slot))
                        }
                    }
                }
                val matchedValues = new ArrayList<String>(matchedSet)
                if (matchedValues.empty && slot.defaultPlugin !== null && !slot.defaultPlugin.eIsProxy) {
                    matchedValues.add(resolveSlotValueForPlugin(slot.defaultPlugin, slot))
                }
                if (!matchedValues.empty) {
                    result.add(new SlotParamEntry(paramName, matchedValues, slot.multiple))
                }
            }
        }
        return result
    }

    def private String resolveSlotValueForPlugin(Plugin plugin, PluginSlot slot) {
        return PluginBases.slotValue(plugin, slot)
    }

    def boolean hasAutoSlotParameters(RosNode component) {
        return !getSlotParameterEntries(component).empty
    }
    def static String removeLeadingSlash(String input) {
        if (input !== null && input.startsWith("/")) {
            return input.substring(1)
    }
        return input
    }
    //Launch files generators
//  def check_ns(ComponentInterface component){
//      if (component.hasNS){
//          return component.get_ns();
//      }else {
//          return "";
//      }
//  }
//  def boolean hasNS(ComponentInterface component){
//      if(!component.nameSpace.nullOrEmpty){
//          return true;
//      }else{
//          return false
//      }
//  }
//  def String get_ns(ComponentInterface component){
//      return component.nameSpace.replaceFirst("/","");
//  }
//
//  def compile_pkg_type(ComponentInterface component)
//'''«IF !(component.fromRosNode===null) »«component.fromRosNode.getPackageType_node»«ELSEIF !PackageSet && !component.rospublisher.empty»«FOR Rospublisher:component.rospublisher»«IF !PackageSet»«Rospublisher.publisher.getPackageType_pub()»«ENDIF»«ENDFOR»«ELSEIF !PackageSet && !component.rossubscriber.empty»«FOR Rossubscriber:component.rossubscriber»«IF !PackageSet»«Rossubscriber.subscriber.getPackageType_sub()»«ENDIF»«ENDFOR»«ELSEIF !PackageSet && !component.rosserviceserver.empty»«FOR Rosserviceserver:component.rosserviceserver»«IF !PackageSet»«Rosserviceserver.srvserver.getPackageType_srvserv()»«ENDIF»«ENDFOR»«ELSEIF !PackageSet && !component.rosserviceclient.empty»«FOR Rosserviceclient:component.rosserviceclient»«IF !PackageSet»«Rosserviceclient.srvclient.getPackageType_srvcli()»«ENDIF»«ENDFOR»«ELSEIF !PackageSet && !component.rosparameter.empty»«FOR Rosparameter:component.rosparameter»«IF !PackageSet»«Rosparameter.parameter.getPackageType_rosparam()»«ENDIF»«ENDFOR»«ELSEIF !PackageSet && !component.rosactionserver.empty»«FOR RosActionSever:component.rosactionserver»«IF !PackageSet»«RosActionSever.actserver.getPackageType_actserver()»«ENDIF»«ENDFOR»«ELSEIF !PackageSet && !component.rosactionclient.empty»«FOR RosActionClient:component.rosactionclient»«IF !PackageSet»«RosActionClient.actclient.getPackageType_actclient()»«ENDIF»«ENDFOR»«ENDIF»'''
//
//  def getPackageType_pub(Publisher publisher){
//      return publisher.eContainer.eContainer.eContainer as PackageImpl;
//  }
//  def getPackageType_sub(Subscriber subscriber){
//      return subscriber.eContainer.eContainer.eContainer as PackageImpl;
//  }
//  def getPackageType_srvserv(ServiceServer serviceserver){
//      return serviceserver.eContainer.eContainer.eContainer as PackageImpl;
//  }
//  def getPackageType_srvcli(ServiceClient serviceclient){
//      return serviceclient.eContainer.eContainer.eContainer as PackageImpl;
//  }
//  def getPackageType_actserver(ActionServer actionserver){
//      return actionserver.eContainer.eContainer.eContainer as PackageImpl;
//  }
//  def getPackageType_actclient(ActionClient actionclient){
//      return actionclient.eContainer.eContainer.eContainer as PackageImpl;
//  }
//  def getPackageType_rosparam (Parameter param){
//      return param.eContainer.eContainer.eContainer as PackageImpl;
//  }
//  def getPackageType_node (Node node){
//      return node.eContainer.eContainer as PackageImpl;
//  }

}
