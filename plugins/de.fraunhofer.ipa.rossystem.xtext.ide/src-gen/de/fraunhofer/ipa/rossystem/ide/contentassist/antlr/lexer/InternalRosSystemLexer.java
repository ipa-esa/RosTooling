package de.fraunhofer.ipa.rossystem.ide.contentassist.antlr.lexer;

// Hack: Use our own Lexer superclass by means of import. 
// Currently there is no other way to specify the superclass for the lexer.
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.Lexer;


import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalRosSystemLexer extends Lexer {
    public static final int Connections=9;
    public static final int Node=62;
    public static final int RULE_DATE_TIME=89;
    public static final int LaunchArguments=6;
    public static final int String=31;
    public static final int Processes=14;
    public static final int Int16=44;
    public static final int SubSystems=12;
    public static final int Float32=23;
    public static final int Goal=59;
    public static final int Bool=56;
    public static final int Uint16=38;
    public static final int Boolean=21;
    public static final int Sub=48;
    public static final int Uint8=50;
    public static final int Parameters=11;
    public static final int RULE_ID=90;
    public static final int RULE_DIGIT=79;
    public static final int GlobalNamespace=7;
    public static final int Namespace=13;
    public static final int Header=30;
    public static final int RULE_INT=92;
    public static final int Byte=57;
    public static final int RULE_ML_COMMENT=99;
    public static final int LeftSquareBracket=75;
    public static final int Ac=54;
    public static final int Base64=28;
    public static final int Comma=70;
    public static final int As=55;
    public static final int HyphenMinus=71;
    public static final int RULE_MESSAGE_ASIGMENT=93;
    public static final int Int32=45;
    public static final int Char=58;
    public static final int LessThanSignEqualsSign=69;
    public static final int RightCurlyBracket=78;
    public static final int RULE_DECINT=82;
    public static final int Uint32=39;
    public static final int FullStop=72;
    public static final int RULE_HOUR=87;
    public static final int Int8=60;
    public static final int Default=17;
    public static final int CommercialAt=74;
    public static final int Sc=63;
    public static final int Type=66;
    public static final int Float64=24;
    public static final int RULE_BINARY=80;
    public static final int String_1=37;
    public static final int Ss=64;
    public static final int RULE_DAY=84;
    public static final int RULE_BEGIN=94;
    public static final int RULE_BOOLEAN=81;
    public static final int RelativeNamespace=4;
    public static final int RULE_YEAR=86;
    public static final int Result=35;
    public static final int Name=61;
    public static final int RULE_MIN_SEC=88;
    public static final int ParameterAny=8;
    public static final int List=53;
    public static final int RightSquareBracket=76;
    public static final int PrivateNamespace=5;
    public static final int GraphName=15;
    public static final int Duration=18;
    public static final int Double=29;
    public static final int Type_1=49;
    public static final int Value=51;
    public static final int Uint64=40;
    public static final int FromFile=16;
    public static final int Action=33;
    public static final int RULE_END=95;
    public static final int Message=25;
    public static final int Value_1=41;
    public static final int Time=65;
    public static final int RULE_STRING=91;
    public static final int Any=67;
    public static final int Struct=32;
    public static final int RULE_SL_COMMENT=96;
    public static final int Slots=36;
    public static final int RULE_DOUBLE=83;
    public static final int Feedback=19;
    public static final int RULE_ROS_CONVENTION_A=97;
    public static final int RULE_ROS_CONVENTION_PARAM=98;
    public static final int Colon=73;
    public static final int Pub=47;
    public static final int EOF=-1;
    public static final int Ns=68;
    public static final int RULE_WS=100;
    public static final int LeftCurlyBracket=77;
    public static final int Service=27;
    public static final int From=43;
    public static final int RULE_ANY_OTHER=101;
    public static final int Nodes=34;
    public static final int Date=52;
    public static final int Interfaces=10;
    public static final int Threads=20;
    public static final int Integer=22;
    public static final int Array=42;
    public static final int Int64=46;
    public static final int Param=26;
    public static final int RULE_MONTH=85;

    // delegates
    // delegators

    public InternalRosSystemLexer() {;} 
    public InternalRosSystemLexer(CharStream input) {
        this(input, new RecognizerSharedState());
    }
    public InternalRosSystemLexer(CharStream input, RecognizerSharedState state) {
        super(input,state);

    }
    public String getGrammarFileName() { return "InternalRosSystemLexer.g"; }

    // $ANTLR start "RelativeNamespace"
    public final void mRelativeNamespace() throws RecognitionException {
        try {
            int _type = RelativeNamespace;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:14:19: ( 'RelativeNamespace' )
            // InternalRosSystemLexer.g:14:21: 'RelativeNamespace'
            {
            match("RelativeNamespace"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RelativeNamespace"

    // $ANTLR start "PrivateNamespace"
    public final void mPrivateNamespace() throws RecognitionException {
        try {
            int _type = PrivateNamespace;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:16:18: ( 'PrivateNamespace' )
            // InternalRosSystemLexer.g:16:20: 'PrivateNamespace'
            {
            match("PrivateNamespace"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "PrivateNamespace"

    // $ANTLR start "LaunchArguments"
    public final void mLaunchArguments() throws RecognitionException {
        try {
            int _type = LaunchArguments;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:18:17: ( 'launchArguments:' )
            // InternalRosSystemLexer.g:18:19: 'launchArguments:'
            {
            match("launchArguments:"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "LaunchArguments"

    // $ANTLR start "GlobalNamespace"
    public final void mGlobalNamespace() throws RecognitionException {
        try {
            int _type = GlobalNamespace;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:20:17: ( 'GlobalNamespace' )
            // InternalRosSystemLexer.g:20:19: 'GlobalNamespace'
            {
            match("GlobalNamespace"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "GlobalNamespace"

    // $ANTLR start "ParameterAny"
    public final void mParameterAny() throws RecognitionException {
        try {
            int _type = ParameterAny;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:22:14: ( 'ParameterAny' )
            // InternalRosSystemLexer.g:22:16: 'ParameterAny'
            {
            match("ParameterAny"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "ParameterAny"

    // $ANTLR start "Connections"
    public final void mConnections() throws RecognitionException {
        try {
            int _type = Connections;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:24:13: ( 'connections:' )
            // InternalRosSystemLexer.g:24:15: 'connections:'
            {
            match("connections:"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Connections"

    // $ANTLR start "Interfaces"
    public final void mInterfaces() throws RecognitionException {
        try {
            int _type = Interfaces;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:26:12: ( 'interfaces:' )
            // InternalRosSystemLexer.g:26:14: 'interfaces:'
            {
            match("interfaces:"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Interfaces"

    // $ANTLR start "Parameters"
    public final void mParameters() throws RecognitionException {
        try {
            int _type = Parameters;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:28:12: ( 'parameters:' )
            // InternalRosSystemLexer.g:28:14: 'parameters:'
            {
            match("parameters:"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Parameters"

    // $ANTLR start "SubSystems"
    public final void mSubSystems() throws RecognitionException {
        try {
            int _type = SubSystems;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:30:12: ( 'subSystems:' )
            // InternalRosSystemLexer.g:30:14: 'subSystems:'
            {
            match("subSystems:"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "SubSystems"

    // $ANTLR start "Namespace"
    public final void mNamespace() throws RecognitionException {
        try {
            int _type = Namespace;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:32:11: ( 'namespace:' )
            // InternalRosSystemLexer.g:32:13: 'namespace:'
            {
            match("namespace:"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Namespace"

    // $ANTLR start "Processes"
    public final void mProcesses() throws RecognitionException {
        try {
            int _type = Processes;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:34:11: ( 'processes:' )
            // InternalRosSystemLexer.g:34:13: 'processes:'
            {
            match("processes:"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Processes"

    // $ANTLR start "GraphName"
    public final void mGraphName() throws RecognitionException {
        try {
            int _type = GraphName;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:36:11: ( 'GraphName' )
            // InternalRosSystemLexer.g:36:13: 'GraphName'
            {
            match("GraphName"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "GraphName"

    // $ANTLR start "FromFile"
    public final void mFromFile() throws RecognitionException {
        try {
            int _type = FromFile;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:38:10: ( 'fromFile:' )
            // InternalRosSystemLexer.g:38:12: 'fromFile:'
            {
            match("fromFile:"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "FromFile"

    // $ANTLR start "Default"
    public final void mDefault() throws RecognitionException {
        try {
            int _type = Default;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:40:9: ( 'default:' )
            // InternalRosSystemLexer.g:40:11: 'default:'
            {
            match("default:"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Default"

    // $ANTLR start "Duration"
    public final void mDuration() throws RecognitionException {
        try {
            int _type = Duration;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:42:10: ( 'duration' )
            // InternalRosSystemLexer.g:42:12: 'duration'
            {
            match("duration"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Duration"

    // $ANTLR start "Feedback"
    public final void mFeedback() throws RecognitionException {
        try {
            int _type = Feedback;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:44:10: ( 'feedback' )
            // InternalRosSystemLexer.g:44:12: 'feedback'
            {
            match("feedback"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Feedback"

    // $ANTLR start "Threads"
    public final void mThreads() throws RecognitionException {
        try {
            int _type = Threads;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:46:9: ( 'threads:' )
            // InternalRosSystemLexer.g:46:11: 'threads:'
            {
            match("threads:"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Threads"

    // $ANTLR start "Boolean"
    public final void mBoolean() throws RecognitionException {
        try {
            int _type = Boolean;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:48:9: ( 'Boolean' )
            // InternalRosSystemLexer.g:48:11: 'Boolean'
            {
            match("Boolean"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Boolean"

    // $ANTLR start "Integer"
    public final void mInteger() throws RecognitionException {
        try {
            int _type = Integer;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:50:9: ( 'Integer' )
            // InternalRosSystemLexer.g:50:11: 'Integer'
            {
            match("Integer"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Integer"

    // $ANTLR start "Float32"
    public final void mFloat32() throws RecognitionException {
        try {
            int _type = Float32;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:52:9: ( 'float32' )
            // InternalRosSystemLexer.g:52:11: 'float32'
            {
            match("float32"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Float32"

    // $ANTLR start "Float64"
    public final void mFloat64() throws RecognitionException {
        try {
            int _type = Float64;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:54:9: ( 'float64' )
            // InternalRosSystemLexer.g:54:11: 'float64'
            {
            match("float64"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Float64"

    // $ANTLR start "Message"
    public final void mMessage() throws RecognitionException {
        try {
            int _type = Message;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:56:9: ( 'message' )
            // InternalRosSystemLexer.g:56:11: 'message'
            {
            match("message"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Message"

    // $ANTLR start "Param"
    public final void mParam() throws RecognitionException {
        try {
            int _type = Param;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:58:7: ( 'param->' )
            // InternalRosSystemLexer.g:58:9: 'param->'
            {
            match("param->"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Param"

    // $ANTLR start "Service"
    public final void mService() throws RecognitionException {
        try {
            int _type = Service;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:60:9: ( 'service' )
            // InternalRosSystemLexer.g:60:11: 'service'
            {
            match("service"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Service"

    // $ANTLR start "Base64"
    public final void mBase64() throws RecognitionException {
        try {
            int _type = Base64;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:62:8: ( 'Base64' )
            // InternalRosSystemLexer.g:62:10: 'Base64'
            {
            match("Base64"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Base64"

    // $ANTLR start "Double"
    public final void mDouble() throws RecognitionException {
        try {
            int _type = Double;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:64:8: ( 'Double' )
            // InternalRosSystemLexer.g:64:10: 'Double'
            {
            match("Double"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Double"

    // $ANTLR start "Header"
    public final void mHeader() throws RecognitionException {
        try {
            int _type = Header;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:66:8: ( 'Header' )
            // InternalRosSystemLexer.g:66:10: 'Header'
            {
            match("Header"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Header"

    // $ANTLR start "String"
    public final void mString() throws RecognitionException {
        try {
            int _type = String;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:68:8: ( 'String' )
            // InternalRosSystemLexer.g:68:10: 'String'
            {
            match("String"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "String"

    // $ANTLR start "Struct"
    public final void mStruct() throws RecognitionException {
        try {
            int _type = Struct;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:70:8: ( 'Struct' )
            // InternalRosSystemLexer.g:70:10: 'Struct'
            {
            match("Struct"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Struct"

    // $ANTLR start "Action"
    public final void mAction() throws RecognitionException {
        try {
            int _type = Action;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:72:8: ( 'action' )
            // InternalRosSystemLexer.g:72:10: 'action'
            {
            match("action"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Action"

    // $ANTLR start "Nodes"
    public final void mNodes() throws RecognitionException {
        try {
            int _type = Nodes;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:74:7: ( 'nodes:' )
            // InternalRosSystemLexer.g:74:9: 'nodes:'
            {
            match("nodes:"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Nodes"

    // $ANTLR start "Result"
    public final void mResult() throws RecognitionException {
        try {
            int _type = Result;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:76:8: ( 'result' )
            // InternalRosSystemLexer.g:76:10: 'result'
            {
            match("result"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Result"

    // $ANTLR start "Slots"
    public final void mSlots() throws RecognitionException {
        try {
            int _type = Slots;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:78:7: ( 'slots:' )
            // InternalRosSystemLexer.g:78:9: 'slots:'
            {
            match("slots:"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Slots"

    // $ANTLR start "String_1"
    public final void mString_1() throws RecognitionException {
        try {
            int _type = String_1;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:80:10: ( 'string' )
            // InternalRosSystemLexer.g:80:12: 'string'
            {
            match("string"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "String_1"

    // $ANTLR start "Uint16"
    public final void mUint16() throws RecognitionException {
        try {
            int _type = Uint16;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:82:8: ( 'uint16' )
            // InternalRosSystemLexer.g:82:10: 'uint16'
            {
            match("uint16"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Uint16"

    // $ANTLR start "Uint32"
    public final void mUint32() throws RecognitionException {
        try {
            int _type = Uint32;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:84:8: ( 'uint32' )
            // InternalRosSystemLexer.g:84:10: 'uint32'
            {
            match("uint32"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Uint32"

    // $ANTLR start "Uint64"
    public final void mUint64() throws RecognitionException {
        try {
            int _type = Uint64;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:86:8: ( 'uint64' )
            // InternalRosSystemLexer.g:86:10: 'uint64'
            {
            match("uint64"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Uint64"

    // $ANTLR start "Value_1"
    public final void mValue_1() throws RecognitionException {
        try {
            int _type = Value_1;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:88:9: ( 'value:' )
            // InternalRosSystemLexer.g:88:11: 'value:'
            {
            match("value:"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Value_1"

    // $ANTLR start "Array"
    public final void mArray() throws RecognitionException {
        try {
            int _type = Array;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:90:7: ( 'Array' )
            // InternalRosSystemLexer.g:90:9: 'Array'
            {
            match("Array"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Array"

    // $ANTLR start "From"
    public final void mFrom() throws RecognitionException {
        try {
            int _type = From;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:92:6: ( 'from:' )
            // InternalRosSystemLexer.g:92:8: 'from:'
            {
            match("from:"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "From"

    // $ANTLR start "Int16"
    public final void mInt16() throws RecognitionException {
        try {
            int _type = Int16;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:94:7: ( 'int16' )
            // InternalRosSystemLexer.g:94:9: 'int16'
            {
            match("int16"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Int16"

    // $ANTLR start "Int32"
    public final void mInt32() throws RecognitionException {
        try {
            int _type = Int32;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:96:7: ( 'int32' )
            // InternalRosSystemLexer.g:96:9: 'int32'
            {
            match("int32"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Int32"

    // $ANTLR start "Int64"
    public final void mInt64() throws RecognitionException {
        try {
            int _type = Int64;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:98:7: ( 'int64' )
            // InternalRosSystemLexer.g:98:9: 'int64'
            {
            match("int64"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Int64"

    // $ANTLR start "Pub"
    public final void mPub() throws RecognitionException {
        try {
            int _type = Pub;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:100:5: ( 'pub->' )
            // InternalRosSystemLexer.g:100:7: 'pub->'
            {
            match("pub->"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Pub"

    // $ANTLR start "Sub"
    public final void mSub() throws RecognitionException {
        try {
            int _type = Sub;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:102:5: ( 'sub->' )
            // InternalRosSystemLexer.g:102:7: 'sub->'
            {
            match("sub->"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Sub"

    // $ANTLR start "Type_1"
    public final void mType_1() throws RecognitionException {
        try {
            int _type = Type_1;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:104:8: ( 'type:' )
            // InternalRosSystemLexer.g:104:10: 'type:'
            {
            match("type:"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Type_1"

    // $ANTLR start "Uint8"
    public final void mUint8() throws RecognitionException {
        try {
            int _type = Uint8;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:106:7: ( 'uint8' )
            // InternalRosSystemLexer.g:106:9: 'uint8'
            {
            match("uint8"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Uint8"

    // $ANTLR start "Value"
    public final void mValue() throws RecognitionException {
        try {
            int _type = Value;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:108:7: ( 'value' )
            // InternalRosSystemLexer.g:108:9: 'value'
            {
            match("value"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Value"

    // $ANTLR start "Date"
    public final void mDate() throws RecognitionException {
        try {
            int _type = Date;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:110:6: ( 'Date' )
            // InternalRosSystemLexer.g:110:8: 'Date'
            {
            match("Date"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Date"

    // $ANTLR start "List"
    public final void mList() throws RecognitionException {
        try {
            int _type = List;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:112:6: ( 'List' )
            // InternalRosSystemLexer.g:112:8: 'List'
            {
            match("List"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "List"

    // $ANTLR start "Ac"
    public final void mAc() throws RecognitionException {
        try {
            int _type = Ac;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:114:4: ( 'ac->' )
            // InternalRosSystemLexer.g:114:6: 'ac->'
            {
            match("ac->"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Ac"

    // $ANTLR start "As"
    public final void mAs() throws RecognitionException {
        try {
            int _type = As;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:116:4: ( 'as->' )
            // InternalRosSystemLexer.g:116:6: 'as->'
            {
            match("as->"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "As"

    // $ANTLR start "Bool"
    public final void mBool() throws RecognitionException {
        try {
            int _type = Bool;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:118:6: ( 'bool' )
            // InternalRosSystemLexer.g:118:8: 'bool'
            {
            match("bool"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Bool"

    // $ANTLR start "Byte"
    public final void mByte() throws RecognitionException {
        try {
            int _type = Byte;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:120:6: ( 'byte' )
            // InternalRosSystemLexer.g:120:8: 'byte'
            {
            match("byte"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Byte"

    // $ANTLR start "Char"
    public final void mChar() throws RecognitionException {
        try {
            int _type = Char;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:122:6: ( 'char' )
            // InternalRosSystemLexer.g:122:8: 'char'
            {
            match("char"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Char"

    // $ANTLR start "Goal"
    public final void mGoal() throws RecognitionException {
        try {
            int _type = Goal;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:124:6: ( 'goal' )
            // InternalRosSystemLexer.g:124:8: 'goal'
            {
            match("goal"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Goal"

    // $ANTLR start "Int8"
    public final void mInt8() throws RecognitionException {
        try {
            int _type = Int8;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:126:6: ( 'int8' )
            // InternalRosSystemLexer.g:126:8: 'int8'
            {
            match("int8"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Int8"

    // $ANTLR start "Name"
    public final void mName() throws RecognitionException {
        try {
            int _type = Name;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:128:6: ( 'name' )
            // InternalRosSystemLexer.g:128:8: 'name'
            {
            match("name"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Name"

    // $ANTLR start "Node"
    public final void mNode() throws RecognitionException {
        try {
            int _type = Node;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:130:6: ( 'node' )
            // InternalRosSystemLexer.g:130:8: 'node'
            {
            match("node"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Node"

    // $ANTLR start "Sc"
    public final void mSc() throws RecognitionException {
        try {
            int _type = Sc;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:132:4: ( 'sc->' )
            // InternalRosSystemLexer.g:132:6: 'sc->'
            {
            match("sc->"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Sc"

    // $ANTLR start "Ss"
    public final void mSs() throws RecognitionException {
        try {
            int _type = Ss;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:134:4: ( 'ss->' )
            // InternalRosSystemLexer.g:134:6: 'ss->'
            {
            match("ss->"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Ss"

    // $ANTLR start "Time"
    public final void mTime() throws RecognitionException {
        try {
            int _type = Time;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:136:6: ( 'time' )
            // InternalRosSystemLexer.g:136:8: 'time'
            {
            match("time"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Time"

    // $ANTLR start "Type"
    public final void mType() throws RecognitionException {
        try {
            int _type = Type;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:138:6: ( 'type' )
            // InternalRosSystemLexer.g:138:8: 'type'
            {
            match("type"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Type"

    // $ANTLR start "Any"
    public final void mAny() throws RecognitionException {
        try {
            int _type = Any;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:140:5: ( 'Any' )
            // InternalRosSystemLexer.g:140:7: 'Any'
            {
            match("Any"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Any"

    // $ANTLR start "Ns"
    public final void mNs() throws RecognitionException {
        try {
            int _type = Ns;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:142:4: ( 'ns:' )
            // InternalRosSystemLexer.g:142:6: 'ns:'
            {
            match("ns:"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Ns"

    // $ANTLR start "LessThanSignEqualsSign"
    public final void mLessThanSignEqualsSign() throws RecognitionException {
        try {
            int _type = LessThanSignEqualsSign;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:144:24: ( '<=' )
            // InternalRosSystemLexer.g:144:26: '<='
            {
            match("<="); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "LessThanSignEqualsSign"

    // $ANTLR start "Comma"
    public final void mComma() throws RecognitionException {
        try {
            int _type = Comma;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:146:7: ( ',' )
            // InternalRosSystemLexer.g:146:9: ','
            {
            match(','); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Comma"

    // $ANTLR start "HyphenMinus"
    public final void mHyphenMinus() throws RecognitionException {
        try {
            int _type = HyphenMinus;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:148:13: ( '-' )
            // InternalRosSystemLexer.g:148:15: '-'
            {
            match('-'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "HyphenMinus"

    // $ANTLR start "FullStop"
    public final void mFullStop() throws RecognitionException {
        try {
            int _type = FullStop;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:150:10: ( '.' )
            // InternalRosSystemLexer.g:150:12: '.'
            {
            match('.'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "FullStop"

    // $ANTLR start "Colon"
    public final void mColon() throws RecognitionException {
        try {
            int _type = Colon;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:152:7: ( ':' )
            // InternalRosSystemLexer.g:152:9: ':'
            {
            match(':'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "Colon"

    // $ANTLR start "CommercialAt"
    public final void mCommercialAt() throws RecognitionException {
        try {
            int _type = CommercialAt;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:154:14: ( '@' )
            // InternalRosSystemLexer.g:154:16: '@'
            {
            match('@'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "CommercialAt"

    // $ANTLR start "LeftSquareBracket"
    public final void mLeftSquareBracket() throws RecognitionException {
        try {
            int _type = LeftSquareBracket;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:156:19: ( '[' )
            // InternalRosSystemLexer.g:156:21: '['
            {
            match('['); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "LeftSquareBracket"

    // $ANTLR start "RightSquareBracket"
    public final void mRightSquareBracket() throws RecognitionException {
        try {
            int _type = RightSquareBracket;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:158:20: ( ']' )
            // InternalRosSystemLexer.g:158:22: ']'
            {
            match(']'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RightSquareBracket"

    // $ANTLR start "LeftCurlyBracket"
    public final void mLeftCurlyBracket() throws RecognitionException {
        try {
            int _type = LeftCurlyBracket;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:160:18: ( '{' )
            // InternalRosSystemLexer.g:160:20: '{'
            {
            match('{'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "LeftCurlyBracket"

    // $ANTLR start "RightCurlyBracket"
    public final void mRightCurlyBracket() throws RecognitionException {
        try {
            int _type = RightCurlyBracket;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:162:19: ( '}' )
            // InternalRosSystemLexer.g:162:21: '}'
            {
            match('}'); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RightCurlyBracket"

    // $ANTLR start "RULE_DIGIT"
    public final void mRULE_DIGIT() throws RecognitionException {
        try {
            // InternalRosSystemLexer.g:164:21: ( '0' .. '9' )
            // InternalRosSystemLexer.g:164:23: '0' .. '9'
            {
            matchRange('0','9'); 

            }

        }
        finally {
        }
    }
    // $ANTLR end "RULE_DIGIT"

    // $ANTLR start "RULE_BINARY"
    public final void mRULE_BINARY() throws RecognitionException {
        try {
            int _type = RULE_BINARY;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:166:13: ( ( '0b' | '0B' ) ( '0' | '1' )+ )
            // InternalRosSystemLexer.g:166:15: ( '0b' | '0B' ) ( '0' | '1' )+
            {
            // InternalRosSystemLexer.g:166:15: ( '0b' | '0B' )
            int alt1=2;
            int LA1_0 = input.LA(1);

            if ( (LA1_0=='0') ) {
                int LA1_1 = input.LA(2);

                if ( (LA1_1=='b') ) {
                    alt1=1;
                }
                else if ( (LA1_1=='B') ) {
                    alt1=2;
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 1, 1, input);

                    throw nvae;
                }
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 1, 0, input);

                throw nvae;
            }
            switch (alt1) {
                case 1 :
                    // InternalRosSystemLexer.g:166:16: '0b'
                    {
                    match("0b"); 


                    }
                    break;
                case 2 :
                    // InternalRosSystemLexer.g:166:21: '0B'
                    {
                    match("0B"); 


                    }
                    break;

            }

            // InternalRosSystemLexer.g:166:27: ( '0' | '1' )+
            int cnt2=0;
            loop2:
            do {
                int alt2=2;
                int LA2_0 = input.LA(1);

                if ( ((LA2_0>='0' && LA2_0<='1')) ) {
                    alt2=1;
                }


                switch (alt2) {
            	case 1 :
            	    // InternalRosSystemLexer.g:
            	    {
            	    if ( (input.LA(1)>='0' && input.LA(1)<='1') ) {
            	        input.consume();

            	    }
            	    else {
            	        MismatchedSetException mse = new MismatchedSetException(null,input);
            	        recover(mse);
            	        throw mse;}


            	    }
            	    break;

            	default :
            	    if ( cnt2 >= 1 ) break loop2;
                        EarlyExitException eee =
                            new EarlyExitException(2, input);
                        throw eee;
                }
                cnt2++;
            } while (true);


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_BINARY"

    // $ANTLR start "RULE_BOOLEAN"
    public final void mRULE_BOOLEAN() throws RecognitionException {
        try {
            int _type = RULE_BOOLEAN;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:168:14: ( ( 'true' | 'false' ) )
            // InternalRosSystemLexer.g:168:16: ( 'true' | 'false' )
            {
            // InternalRosSystemLexer.g:168:16: ( 'true' | 'false' )
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0=='t') ) {
                alt3=1;
            }
            else if ( (LA3_0=='f') ) {
                alt3=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 3, 0, input);

                throw nvae;
            }
            switch (alt3) {
                case 1 :
                    // InternalRosSystemLexer.g:168:17: 'true'
                    {
                    match("true"); 


                    }
                    break;
                case 2 :
                    // InternalRosSystemLexer.g:168:24: 'false'
                    {
                    match("false"); 


                    }
                    break;

            }


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_BOOLEAN"

    // $ANTLR start "RULE_DOUBLE"
    public final void mRULE_DOUBLE() throws RecognitionException {
        try {
            int _type = RULE_DOUBLE;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:170:13: ( ( ( RULE_DIGIT )* | '-' ( RULE_DIGIT )* ) ( '.' ( RULE_DECINT )* | ( '.' ( RULE_DIGIT )* )? ( 'E' | 'e' ) ( '-' | '+' )? ( RULE_DIGIT )* ) )
            // InternalRosSystemLexer.g:170:15: ( ( RULE_DIGIT )* | '-' ( RULE_DIGIT )* ) ( '.' ( RULE_DECINT )* | ( '.' ( RULE_DIGIT )* )? ( 'E' | 'e' ) ( '-' | '+' )? ( RULE_DIGIT )* )
            {
            // InternalRosSystemLexer.g:170:15: ( ( RULE_DIGIT )* | '-' ( RULE_DIGIT )* )
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0=='.'||(LA6_0>='0' && LA6_0<='9')||LA6_0=='E'||LA6_0=='e') ) {
                alt6=1;
            }
            else if ( (LA6_0=='-') ) {
                alt6=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 6, 0, input);

                throw nvae;
            }
            switch (alt6) {
                case 1 :
                    // InternalRosSystemLexer.g:170:16: ( RULE_DIGIT )*
                    {
                    // InternalRosSystemLexer.g:170:16: ( RULE_DIGIT )*
                    loop4:
                    do {
                        int alt4=2;
                        int LA4_0 = input.LA(1);

                        if ( ((LA4_0>='0' && LA4_0<='9')) ) {
                            alt4=1;
                        }


                        switch (alt4) {
                    	case 1 :
                    	    // InternalRosSystemLexer.g:170:16: RULE_DIGIT
                    	    {
                    	    mRULE_DIGIT(); 

                    	    }
                    	    break;

                    	default :
                    	    break loop4;
                        }
                    } while (true);


                    }
                    break;
                case 2 :
                    // InternalRosSystemLexer.g:170:28: '-' ( RULE_DIGIT )*
                    {
                    match('-'); 
                    // InternalRosSystemLexer.g:170:32: ( RULE_DIGIT )*
                    loop5:
                    do {
                        int alt5=2;
                        int LA5_0 = input.LA(1);

                        if ( ((LA5_0>='0' && LA5_0<='9')) ) {
                            alt5=1;
                        }


                        switch (alt5) {
                    	case 1 :
                    	    // InternalRosSystemLexer.g:170:32: RULE_DIGIT
                    	    {
                    	    mRULE_DIGIT(); 

                    	    }
                    	    break;

                    	default :
                    	    break loop5;
                        }
                    } while (true);


                    }
                    break;

            }

            // InternalRosSystemLexer.g:170:45: ( '.' ( RULE_DECINT )* | ( '.' ( RULE_DIGIT )* )? ( 'E' | 'e' ) ( '-' | '+' )? ( RULE_DIGIT )* )
            int alt12=2;
            alt12 = dfa12.predict(input);
            switch (alt12) {
                case 1 :
                    // InternalRosSystemLexer.g:170:46: '.' ( RULE_DECINT )*
                    {
                    match('.'); 
                    // InternalRosSystemLexer.g:170:50: ( RULE_DECINT )*
                    loop7:
                    do {
                        int alt7=2;
                        int LA7_0 = input.LA(1);

                        if ( (LA7_0=='-'||(LA7_0>='0' && LA7_0<='9')) ) {
                            alt7=1;
                        }


                        switch (alt7) {
                    	case 1 :
                    	    // InternalRosSystemLexer.g:170:50: RULE_DECINT
                    	    {
                    	    mRULE_DECINT(); 

                    	    }
                    	    break;

                    	default :
                    	    break loop7;
                        }
                    } while (true);


                    }
                    break;
                case 2 :
                    // InternalRosSystemLexer.g:170:63: ( '.' ( RULE_DIGIT )* )? ( 'E' | 'e' ) ( '-' | '+' )? ( RULE_DIGIT )*
                    {
                    // InternalRosSystemLexer.g:170:63: ( '.' ( RULE_DIGIT )* )?
                    int alt9=2;
                    int LA9_0 = input.LA(1);

                    if ( (LA9_0=='.') ) {
                        alt9=1;
                    }
                    switch (alt9) {
                        case 1 :
                            // InternalRosSystemLexer.g:170:64: '.' ( RULE_DIGIT )*
                            {
                            match('.'); 
                            // InternalRosSystemLexer.g:170:68: ( RULE_DIGIT )*
                            loop8:
                            do {
                                int alt8=2;
                                int LA8_0 = input.LA(1);

                                if ( ((LA8_0>='0' && LA8_0<='9')) ) {
                                    alt8=1;
                                }


                                switch (alt8) {
                            	case 1 :
                            	    // InternalRosSystemLexer.g:170:68: RULE_DIGIT
                            	    {
                            	    mRULE_DIGIT(); 

                            	    }
                            	    break;

                            	default :
                            	    break loop8;
                                }
                            } while (true);


                            }
                            break;

                    }

                    if ( input.LA(1)=='E'||input.LA(1)=='e' ) {
                        input.consume();

                    }
                    else {
                        MismatchedSetException mse = new MismatchedSetException(null,input);
                        recover(mse);
                        throw mse;}

                    // InternalRosSystemLexer.g:170:92: ( '-' | '+' )?
                    int alt10=2;
                    int LA10_0 = input.LA(1);

                    if ( (LA10_0=='+'||LA10_0=='-') ) {
                        alt10=1;
                    }
                    switch (alt10) {
                        case 1 :
                            // InternalRosSystemLexer.g:
                            {
                            if ( input.LA(1)=='+'||input.LA(1)=='-' ) {
                                input.consume();

                            }
                            else {
                                MismatchedSetException mse = new MismatchedSetException(null,input);
                                recover(mse);
                                throw mse;}


                            }
                            break;

                    }

                    // InternalRosSystemLexer.g:170:103: ( RULE_DIGIT )*
                    loop11:
                    do {
                        int alt11=2;
                        int LA11_0 = input.LA(1);

                        if ( ((LA11_0>='0' && LA11_0<='9')) ) {
                            alt11=1;
                        }


                        switch (alt11) {
                    	case 1 :
                    	    // InternalRosSystemLexer.g:170:103: RULE_DIGIT
                    	    {
                    	    mRULE_DIGIT(); 

                    	    }
                    	    break;

                    	default :
                    	    break loop11;
                        }
                    } while (true);


                    }
                    break;

            }


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_DOUBLE"

    // $ANTLR start "RULE_DECINT"
    public final void mRULE_DECINT() throws RecognitionException {
        try {
            int _type = RULE_DECINT;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:172:13: ( ( '0' | '1' .. '9' ( RULE_DIGIT )* | '-' '0' .. '9' ( RULE_DIGIT )* ) )
            // InternalRosSystemLexer.g:172:15: ( '0' | '1' .. '9' ( RULE_DIGIT )* | '-' '0' .. '9' ( RULE_DIGIT )* )
            {
            // InternalRosSystemLexer.g:172:15: ( '0' | '1' .. '9' ( RULE_DIGIT )* | '-' '0' .. '9' ( RULE_DIGIT )* )
            int alt15=3;
            switch ( input.LA(1) ) {
            case '0':
                {
                alt15=1;
                }
                break;
            case '1':
            case '2':
            case '3':
            case '4':
            case '5':
            case '6':
            case '7':
            case '8':
            case '9':
                {
                alt15=2;
                }
                break;
            case '-':
                {
                alt15=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 15, 0, input);

                throw nvae;
            }

            switch (alt15) {
                case 1 :
                    // InternalRosSystemLexer.g:172:16: '0'
                    {
                    match('0'); 

                    }
                    break;
                case 2 :
                    // InternalRosSystemLexer.g:172:20: '1' .. '9' ( RULE_DIGIT )*
                    {
                    matchRange('1','9'); 
                    // InternalRosSystemLexer.g:172:29: ( RULE_DIGIT )*
                    loop13:
                    do {
                        int alt13=2;
                        int LA13_0 = input.LA(1);

                        if ( ((LA13_0>='0' && LA13_0<='9')) ) {
                            alt13=1;
                        }


                        switch (alt13) {
                    	case 1 :
                    	    // InternalRosSystemLexer.g:172:29: RULE_DIGIT
                    	    {
                    	    mRULE_DIGIT(); 

                    	    }
                    	    break;

                    	default :
                    	    break loop13;
                        }
                    } while (true);


                    }
                    break;
                case 3 :
                    // InternalRosSystemLexer.g:172:41: '-' '0' .. '9' ( RULE_DIGIT )*
                    {
                    match('-'); 
                    matchRange('0','9'); 
                    // InternalRosSystemLexer.g:172:54: ( RULE_DIGIT )*
                    loop14:
                    do {
                        int alt14=2;
                        int LA14_0 = input.LA(1);

                        if ( ((LA14_0>='0' && LA14_0<='9')) ) {
                            alt14=1;
                        }


                        switch (alt14) {
                    	case 1 :
                    	    // InternalRosSystemLexer.g:172:54: RULE_DIGIT
                    	    {
                    	    mRULE_DIGIT(); 

                    	    }
                    	    break;

                    	default :
                    	    break loop14;
                        }
                    } while (true);


                    }
                    break;

            }


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_DECINT"

    // $ANTLR start "RULE_DAY"
    public final void mRULE_DAY() throws RecognitionException {
        try {
            // InternalRosSystemLexer.g:174:19: ( ( '1' .. '9' | '1' .. '3' '0' .. '9' ) )
            // InternalRosSystemLexer.g:174:21: ( '1' .. '9' | '1' .. '3' '0' .. '9' )
            {
            // InternalRosSystemLexer.g:174:21: ( '1' .. '9' | '1' .. '3' '0' .. '9' )
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( ((LA16_0>='1' && LA16_0<='3')) ) {
                int LA16_1 = input.LA(2);

                if ( ((LA16_1>='0' && LA16_1<='9')) ) {
                    alt16=2;
                }
                else {
                    alt16=1;}
            }
            else if ( ((LA16_0>='4' && LA16_0<='9')) ) {
                alt16=1;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 16, 0, input);

                throw nvae;
            }
            switch (alt16) {
                case 1 :
                    // InternalRosSystemLexer.g:174:22: '1' .. '9'
                    {
                    matchRange('1','9'); 

                    }
                    break;
                case 2 :
                    // InternalRosSystemLexer.g:174:31: '1' .. '3' '0' .. '9'
                    {
                    matchRange('1','3'); 
                    matchRange('0','9'); 

                    }
                    break;

            }


            }

        }
        finally {
        }
    }
    // $ANTLR end "RULE_DAY"

    // $ANTLR start "RULE_MONTH"
    public final void mRULE_MONTH() throws RecognitionException {
        try {
            // InternalRosSystemLexer.g:176:21: ( ( '1' .. '9' | '1' '0' .. '2' ) )
            // InternalRosSystemLexer.g:176:23: ( '1' .. '9' | '1' '0' .. '2' )
            {
            // InternalRosSystemLexer.g:176:23: ( '1' .. '9' | '1' '0' .. '2' )
            int alt17=2;
            int LA17_0 = input.LA(1);

            if ( (LA17_0=='1') ) {
                int LA17_1 = input.LA(2);

                if ( ((LA17_1>='0' && LA17_1<='2')) ) {
                    alt17=2;
                }
                else {
                    alt17=1;}
            }
            else if ( ((LA17_0>='2' && LA17_0<='9')) ) {
                alt17=1;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 17, 0, input);

                throw nvae;
            }
            switch (alt17) {
                case 1 :
                    // InternalRosSystemLexer.g:176:24: '1' .. '9'
                    {
                    matchRange('1','9'); 

                    }
                    break;
                case 2 :
                    // InternalRosSystemLexer.g:176:33: '1' '0' .. '2'
                    {
                    match('1'); 
                    matchRange('0','2'); 

                    }
                    break;

            }


            }

        }
        finally {
        }
    }
    // $ANTLR end "RULE_MONTH"

    // $ANTLR start "RULE_YEAR"
    public final void mRULE_YEAR() throws RecognitionException {
        try {
            // InternalRosSystemLexer.g:178:20: ( '0' .. '2' '0' .. '9' '0' .. '9' '0' .. '9' )
            // InternalRosSystemLexer.g:178:22: '0' .. '2' '0' .. '9' '0' .. '9' '0' .. '9'
            {
            matchRange('0','2'); 
            matchRange('0','9'); 
            matchRange('0','9'); 
            matchRange('0','9'); 

            }

        }
        finally {
        }
    }
    // $ANTLR end "RULE_YEAR"

    // $ANTLR start "RULE_HOUR"
    public final void mRULE_HOUR() throws RecognitionException {
        try {
            // InternalRosSystemLexer.g:180:20: ( ( '0' .. '1' '0' .. '9' | '2' '0' .. '3' ) )
            // InternalRosSystemLexer.g:180:22: ( '0' .. '1' '0' .. '9' | '2' '0' .. '3' )
            {
            // InternalRosSystemLexer.g:180:22: ( '0' .. '1' '0' .. '9' | '2' '0' .. '3' )
            int alt18=2;
            int LA18_0 = input.LA(1);

            if ( ((LA18_0>='0' && LA18_0<='1')) ) {
                alt18=1;
            }
            else if ( (LA18_0=='2') ) {
                alt18=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 18, 0, input);

                throw nvae;
            }
            switch (alt18) {
                case 1 :
                    // InternalRosSystemLexer.g:180:23: '0' .. '1' '0' .. '9'
                    {
                    matchRange('0','1'); 
                    matchRange('0','9'); 

                    }
                    break;
                case 2 :
                    // InternalRosSystemLexer.g:180:41: '2' '0' .. '3'
                    {
                    match('2'); 
                    matchRange('0','3'); 

                    }
                    break;

            }


            }

        }
        finally {
        }
    }
    // $ANTLR end "RULE_HOUR"

    // $ANTLR start "RULE_MIN_SEC"
    public final void mRULE_MIN_SEC() throws RecognitionException {
        try {
            // InternalRosSystemLexer.g:182:23: ( '0' .. '5' '0' .. '9' )
            // InternalRosSystemLexer.g:182:25: '0' .. '5' '0' .. '9'
            {
            matchRange('0','5'); 
            matchRange('0','9'); 

            }

        }
        finally {
        }
    }
    // $ANTLR end "RULE_MIN_SEC"

    // $ANTLR start "RULE_DATE_TIME"
    public final void mRULE_DATE_TIME() throws RecognitionException {
        try {
            int _type = RULE_DATE_TIME;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:184:16: ( RULE_YEAR '-' RULE_MONTH '-' RULE_DAY 'T' RULE_HOUR ':' RULE_MIN_SEC ':' RULE_MIN_SEC )
            // InternalRosSystemLexer.g:184:18: RULE_YEAR '-' RULE_MONTH '-' RULE_DAY 'T' RULE_HOUR ':' RULE_MIN_SEC ':' RULE_MIN_SEC
            {
            mRULE_YEAR(); 
            match('-'); 
            mRULE_MONTH(); 
            match('-'); 
            mRULE_DAY(); 
            match('T'); 
            mRULE_HOUR(); 
            match(':'); 
            mRULE_MIN_SEC(); 
            match(':'); 
            mRULE_MIN_SEC(); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_DATE_TIME"

    // $ANTLR start "RULE_MESSAGE_ASIGMENT"
    public final void mRULE_MESSAGE_ASIGMENT() throws RecognitionException {
        try {
            int _type = RULE_MESSAGE_ASIGMENT;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:186:23: ( ( RULE_ID | RULE_STRING ) '=' ( RULE_ID | RULE_STRING | RULE_INT | '-' RULE_INT ) )
            // InternalRosSystemLexer.g:186:25: ( RULE_ID | RULE_STRING ) '=' ( RULE_ID | RULE_STRING | RULE_INT | '-' RULE_INT )
            {
            // InternalRosSystemLexer.g:186:25: ( RULE_ID | RULE_STRING )
            int alt19=2;
            int LA19_0 = input.LA(1);

            if ( ((LA19_0>='A' && LA19_0<='Z')||(LA19_0>='^' && LA19_0<='_')||(LA19_0>='a' && LA19_0<='z')) ) {
                alt19=1;
            }
            else if ( (LA19_0=='\"'||LA19_0=='\'') ) {
                alt19=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 19, 0, input);

                throw nvae;
            }
            switch (alt19) {
                case 1 :
                    // InternalRosSystemLexer.g:186:26: RULE_ID
                    {
                    mRULE_ID(); 

                    }
                    break;
                case 2 :
                    // InternalRosSystemLexer.g:186:34: RULE_STRING
                    {
                    mRULE_STRING(); 

                    }
                    break;

            }

            match('='); 
            // InternalRosSystemLexer.g:186:51: ( RULE_ID | RULE_STRING | RULE_INT | '-' RULE_INT )
            int alt20=4;
            switch ( input.LA(1) ) {
            case 'A':
            case 'B':
            case 'C':
            case 'D':
            case 'E':
            case 'F':
            case 'G':
            case 'H':
            case 'I':
            case 'J':
            case 'K':
            case 'L':
            case 'M':
            case 'N':
            case 'O':
            case 'P':
            case 'Q':
            case 'R':
            case 'S':
            case 'T':
            case 'U':
            case 'V':
            case 'W':
            case 'X':
            case 'Y':
            case 'Z':
            case '^':
            case '_':
            case 'a':
            case 'b':
            case 'c':
            case 'd':
            case 'e':
            case 'f':
            case 'g':
            case 'h':
            case 'i':
            case 'j':
            case 'k':
            case 'l':
            case 'm':
            case 'n':
            case 'o':
            case 'p':
            case 'q':
            case 'r':
            case 's':
            case 't':
            case 'u':
            case 'v':
            case 'w':
            case 'x':
            case 'y':
            case 'z':
                {
                alt20=1;
                }
                break;
            case '\"':
            case '\'':
                {
                alt20=2;
                }
                break;
            case '0':
            case '1':
            case '2':
            case '3':
            case '4':
            case '5':
            case '6':
            case '7':
            case '8':
            case '9':
                {
                alt20=3;
                }
                break;
            case '-':
                {
                alt20=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 20, 0, input);

                throw nvae;
            }

            switch (alt20) {
                case 1 :
                    // InternalRosSystemLexer.g:186:52: RULE_ID
                    {
                    mRULE_ID(); 

                    }
                    break;
                case 2 :
                    // InternalRosSystemLexer.g:186:60: RULE_STRING
                    {
                    mRULE_STRING(); 

                    }
                    break;
                case 3 :
                    // InternalRosSystemLexer.g:186:72: RULE_INT
                    {
                    mRULE_INT(); 

                    }
                    break;
                case 4 :
                    // InternalRosSystemLexer.g:186:81: '-' RULE_INT
                    {
                    match('-'); 
                    mRULE_INT(); 

                    }
                    break;

            }


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_MESSAGE_ASIGMENT"

    // $ANTLR start "RULE_BEGIN"
    public final void mRULE_BEGIN() throws RecognitionException {
        try {
            // InternalRosSystemLexer.g:188:21: ()
            // InternalRosSystemLexer.g:188:23: 
            {
            }

        }
        finally {
        }
    }
    // $ANTLR end "RULE_BEGIN"

    // $ANTLR start "RULE_END"
    public final void mRULE_END() throws RecognitionException {
        try {
            // InternalRosSystemLexer.g:190:19: ()
            // InternalRosSystemLexer.g:190:21: 
            {
            }

        }
        finally {
        }
    }
    // $ANTLR end "RULE_END"

    // $ANTLR start "RULE_SL_COMMENT"
    public final void mRULE_SL_COMMENT() throws RecognitionException {
        try {
            int _type = RULE_SL_COMMENT;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:192:17: ( '#' (~ ( ( '\\n' | '\\r' ) ) )* )
            // InternalRosSystemLexer.g:192:19: '#' (~ ( ( '\\n' | '\\r' ) ) )*
            {
            match('#'); 
            // InternalRosSystemLexer.g:192:23: (~ ( ( '\\n' | '\\r' ) ) )*
            loop21:
            do {
                int alt21=2;
                int LA21_0 = input.LA(1);

                if ( ((LA21_0>='\u0000' && LA21_0<='\t')||(LA21_0>='\u000B' && LA21_0<='\f')||(LA21_0>='\u000E' && LA21_0<='\uFFFF')) ) {
                    alt21=1;
                }


                switch (alt21) {
            	case 1 :
            	    // InternalRosSystemLexer.g:192:23: ~ ( ( '\\n' | '\\r' ) )
            	    {
            	    if ( (input.LA(1)>='\u0000' && input.LA(1)<='\t')||(input.LA(1)>='\u000B' && input.LA(1)<='\f')||(input.LA(1)>='\u000E' && input.LA(1)<='\uFFFF') ) {
            	        input.consume();

            	    }
            	    else {
            	        MismatchedSetException mse = new MismatchedSetException(null,input);
            	        recover(mse);
            	        throw mse;}


            	    }
            	    break;

            	default :
            	    break loop21;
                }
            } while (true);


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_SL_COMMENT"

    // $ANTLR start "RULE_ROS_CONVENTION_A"
    public final void mRULE_ROS_CONVENTION_A() throws RecognitionException {
        try {
            int _type = RULE_ROS_CONVENTION_A;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:194:23: ( ( '/' RULE_ID | RULE_ID '/' )* )
            // InternalRosSystemLexer.g:194:25: ( '/' RULE_ID | RULE_ID '/' )*
            {
            // InternalRosSystemLexer.g:194:25: ( '/' RULE_ID | RULE_ID '/' )*
            loop22:
            do {
                int alt22=3;
                int LA22_0 = input.LA(1);

                if ( (LA22_0=='/') ) {
                    alt22=1;
                }
                else if ( ((LA22_0>='A' && LA22_0<='Z')||(LA22_0>='^' && LA22_0<='_')||(LA22_0>='a' && LA22_0<='z')) ) {
                    alt22=2;
                }


                switch (alt22) {
            	case 1 :
            	    // InternalRosSystemLexer.g:194:26: '/' RULE_ID
            	    {
            	    match('/'); 
            	    mRULE_ID(); 

            	    }
            	    break;
            	case 2 :
            	    // InternalRosSystemLexer.g:194:38: RULE_ID '/'
            	    {
            	    mRULE_ID(); 
            	    match('/'); 

            	    }
            	    break;

            	default :
            	    break loop22;
                }
            } while (true);


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_ROS_CONVENTION_A"

    // $ANTLR start "RULE_ROS_CONVENTION_PARAM"
    public final void mRULE_ROS_CONVENTION_PARAM() throws RecognitionException {
        try {
            int _type = RULE_ROS_CONVENTION_PARAM;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:196:27: ( ( '/' RULE_STRING | RULE_STRING '/' | '~' RULE_STRING )* )
            // InternalRosSystemLexer.g:196:29: ( '/' RULE_STRING | RULE_STRING '/' | '~' RULE_STRING )*
            {
            // InternalRosSystemLexer.g:196:29: ( '/' RULE_STRING | RULE_STRING '/' | '~' RULE_STRING )*
            loop23:
            do {
                int alt23=4;
                switch ( input.LA(1) ) {
                case '/':
                    {
                    alt23=1;
                    }
                    break;
                case '\"':
                case '\'':
                    {
                    alt23=2;
                    }
                    break;
                case '~':
                    {
                    alt23=3;
                    }
                    break;

                }

                switch (alt23) {
            	case 1 :
            	    // InternalRosSystemLexer.g:196:30: '/' RULE_STRING
            	    {
            	    match('/'); 
            	    mRULE_STRING(); 

            	    }
            	    break;
            	case 2 :
            	    // InternalRosSystemLexer.g:196:46: RULE_STRING '/'
            	    {
            	    mRULE_STRING(); 
            	    match('/'); 

            	    }
            	    break;
            	case 3 :
            	    // InternalRosSystemLexer.g:196:62: '~' RULE_STRING
            	    {
            	    match('~'); 
            	    mRULE_STRING(); 

            	    }
            	    break;

            	default :
            	    break loop23;
                }
            } while (true);


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_ROS_CONVENTION_PARAM"

    // $ANTLR start "RULE_ID"
    public final void mRULE_ID() throws RecognitionException {
        try {
            int _type = RULE_ID;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:198:9: ( ( '^' )? ( 'a' .. 'z' | 'A' .. 'Z' | '_' ) ( 'a' .. 'z' | 'A' .. 'Z' | '_' | '0' .. '9' )* )
            // InternalRosSystemLexer.g:198:11: ( '^' )? ( 'a' .. 'z' | 'A' .. 'Z' | '_' ) ( 'a' .. 'z' | 'A' .. 'Z' | '_' | '0' .. '9' )*
            {
            // InternalRosSystemLexer.g:198:11: ( '^' )?
            int alt24=2;
            int LA24_0 = input.LA(1);

            if ( (LA24_0=='^') ) {
                alt24=1;
            }
            switch (alt24) {
                case 1 :
                    // InternalRosSystemLexer.g:198:11: '^'
                    {
                    match('^'); 

                    }
                    break;

            }

            if ( (input.LA(1)>='A' && input.LA(1)<='Z')||input.LA(1)=='_'||(input.LA(1)>='a' && input.LA(1)<='z') ) {
                input.consume();

            }
            else {
                MismatchedSetException mse = new MismatchedSetException(null,input);
                recover(mse);
                throw mse;}

            // InternalRosSystemLexer.g:198:40: ( 'a' .. 'z' | 'A' .. 'Z' | '_' | '0' .. '9' )*
            loop25:
            do {
                int alt25=2;
                int LA25_0 = input.LA(1);

                if ( ((LA25_0>='0' && LA25_0<='9')||(LA25_0>='A' && LA25_0<='Z')||LA25_0=='_'||(LA25_0>='a' && LA25_0<='z')) ) {
                    alt25=1;
                }


                switch (alt25) {
            	case 1 :
            	    // InternalRosSystemLexer.g:
            	    {
            	    if ( (input.LA(1)>='0' && input.LA(1)<='9')||(input.LA(1)>='A' && input.LA(1)<='Z')||input.LA(1)=='_'||(input.LA(1)>='a' && input.LA(1)<='z') ) {
            	        input.consume();

            	    }
            	    else {
            	        MismatchedSetException mse = new MismatchedSetException(null,input);
            	        recover(mse);
            	        throw mse;}


            	    }
            	    break;

            	default :
            	    break loop25;
                }
            } while (true);


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_ID"

    // $ANTLR start "RULE_INT"
    public final void mRULE_INT() throws RecognitionException {
        try {
            int _type = RULE_INT;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:200:10: ( ( '0' .. '9' )+ )
            // InternalRosSystemLexer.g:200:12: ( '0' .. '9' )+
            {
            // InternalRosSystemLexer.g:200:12: ( '0' .. '9' )+
            int cnt26=0;
            loop26:
            do {
                int alt26=2;
                int LA26_0 = input.LA(1);

                if ( ((LA26_0>='0' && LA26_0<='9')) ) {
                    alt26=1;
                }


                switch (alt26) {
            	case 1 :
            	    // InternalRosSystemLexer.g:200:13: '0' .. '9'
            	    {
            	    matchRange('0','9'); 

            	    }
            	    break;

            	default :
            	    if ( cnt26 >= 1 ) break loop26;
                        EarlyExitException eee =
                            new EarlyExitException(26, input);
                        throw eee;
                }
                cnt26++;
            } while (true);


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_INT"

    // $ANTLR start "RULE_STRING"
    public final void mRULE_STRING() throws RecognitionException {
        try {
            int _type = RULE_STRING;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:202:13: ( ( '\"' ( '\\\\' . | ~ ( ( '\\\\' | '\"' ) ) )* '\"' | '\\'' ( '\\\\' . | ~ ( ( '\\\\' | '\\'' ) ) )* '\\'' ) )
            // InternalRosSystemLexer.g:202:15: ( '\"' ( '\\\\' . | ~ ( ( '\\\\' | '\"' ) ) )* '\"' | '\\'' ( '\\\\' . | ~ ( ( '\\\\' | '\\'' ) ) )* '\\'' )
            {
            // InternalRosSystemLexer.g:202:15: ( '\"' ( '\\\\' . | ~ ( ( '\\\\' | '\"' ) ) )* '\"' | '\\'' ( '\\\\' . | ~ ( ( '\\\\' | '\\'' ) ) )* '\\'' )
            int alt29=2;
            int LA29_0 = input.LA(1);

            if ( (LA29_0=='\"') ) {
                alt29=1;
            }
            else if ( (LA29_0=='\'') ) {
                alt29=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 29, 0, input);

                throw nvae;
            }
            switch (alt29) {
                case 1 :
                    // InternalRosSystemLexer.g:202:16: '\"' ( '\\\\' . | ~ ( ( '\\\\' | '\"' ) ) )* '\"'
                    {
                    match('\"'); 
                    // InternalRosSystemLexer.g:202:20: ( '\\\\' . | ~ ( ( '\\\\' | '\"' ) ) )*
                    loop27:
                    do {
                        int alt27=3;
                        int LA27_0 = input.LA(1);

                        if ( (LA27_0=='\\') ) {
                            alt27=1;
                        }
                        else if ( ((LA27_0>='\u0000' && LA27_0<='!')||(LA27_0>='#' && LA27_0<='[')||(LA27_0>=']' && LA27_0<='\uFFFF')) ) {
                            alt27=2;
                        }


                        switch (alt27) {
                    	case 1 :
                    	    // InternalRosSystemLexer.g:202:21: '\\\\' .
                    	    {
                    	    match('\\'); 
                    	    matchAny(); 

                    	    }
                    	    break;
                    	case 2 :
                    	    // InternalRosSystemLexer.g:202:28: ~ ( ( '\\\\' | '\"' ) )
                    	    {
                    	    if ( (input.LA(1)>='\u0000' && input.LA(1)<='!')||(input.LA(1)>='#' && input.LA(1)<='[')||(input.LA(1)>=']' && input.LA(1)<='\uFFFF') ) {
                    	        input.consume();

                    	    }
                    	    else {
                    	        MismatchedSetException mse = new MismatchedSetException(null,input);
                    	        recover(mse);
                    	        throw mse;}


                    	    }
                    	    break;

                    	default :
                    	    break loop27;
                        }
                    } while (true);

                    match('\"'); 

                    }
                    break;
                case 2 :
                    // InternalRosSystemLexer.g:202:48: '\\'' ( '\\\\' . | ~ ( ( '\\\\' | '\\'' ) ) )* '\\''
                    {
                    match('\''); 
                    // InternalRosSystemLexer.g:202:53: ( '\\\\' . | ~ ( ( '\\\\' | '\\'' ) ) )*
                    loop28:
                    do {
                        int alt28=3;
                        int LA28_0 = input.LA(1);

                        if ( (LA28_0=='\\') ) {
                            alt28=1;
                        }
                        else if ( ((LA28_0>='\u0000' && LA28_0<='&')||(LA28_0>='(' && LA28_0<='[')||(LA28_0>=']' && LA28_0<='\uFFFF')) ) {
                            alt28=2;
                        }


                        switch (alt28) {
                    	case 1 :
                    	    // InternalRosSystemLexer.g:202:54: '\\\\' .
                    	    {
                    	    match('\\'); 
                    	    matchAny(); 

                    	    }
                    	    break;
                    	case 2 :
                    	    // InternalRosSystemLexer.g:202:61: ~ ( ( '\\\\' | '\\'' ) )
                    	    {
                    	    if ( (input.LA(1)>='\u0000' && input.LA(1)<='&')||(input.LA(1)>='(' && input.LA(1)<='[')||(input.LA(1)>=']' && input.LA(1)<='\uFFFF') ) {
                    	        input.consume();

                    	    }
                    	    else {
                    	        MismatchedSetException mse = new MismatchedSetException(null,input);
                    	        recover(mse);
                    	        throw mse;}


                    	    }
                    	    break;

                    	default :
                    	    break loop28;
                        }
                    } while (true);

                    match('\''); 

                    }
                    break;

            }


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_STRING"

    // $ANTLR start "RULE_ML_COMMENT"
    public final void mRULE_ML_COMMENT() throws RecognitionException {
        try {
            int _type = RULE_ML_COMMENT;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:204:17: ( '/*' ( options {greedy=false; } : . )* '*/' )
            // InternalRosSystemLexer.g:204:19: '/*' ( options {greedy=false; } : . )* '*/'
            {
            match("/*"); 

            // InternalRosSystemLexer.g:204:24: ( options {greedy=false; } : . )*
            loop30:
            do {
                int alt30=2;
                int LA30_0 = input.LA(1);

                if ( (LA30_0=='*') ) {
                    int LA30_1 = input.LA(2);

                    if ( (LA30_1=='/') ) {
                        alt30=2;
                    }
                    else if ( ((LA30_1>='\u0000' && LA30_1<='.')||(LA30_1>='0' && LA30_1<='\uFFFF')) ) {
                        alt30=1;
                    }


                }
                else if ( ((LA30_0>='\u0000' && LA30_0<=')')||(LA30_0>='+' && LA30_0<='\uFFFF')) ) {
                    alt30=1;
                }


                switch (alt30) {
            	case 1 :
            	    // InternalRosSystemLexer.g:204:52: .
            	    {
            	    matchAny(); 

            	    }
            	    break;

            	default :
            	    break loop30;
                }
            } while (true);

            match("*/"); 


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_ML_COMMENT"

    // $ANTLR start "RULE_WS"
    public final void mRULE_WS() throws RecognitionException {
        try {
            int _type = RULE_WS;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:206:9: ( ( ' ' | '\\t' | '\\r' | '\\n' )+ )
            // InternalRosSystemLexer.g:206:11: ( ' ' | '\\t' | '\\r' | '\\n' )+
            {
            // InternalRosSystemLexer.g:206:11: ( ' ' | '\\t' | '\\r' | '\\n' )+
            int cnt31=0;
            loop31:
            do {
                int alt31=2;
                int LA31_0 = input.LA(1);

                if ( ((LA31_0>='\t' && LA31_0<='\n')||LA31_0=='\r'||LA31_0==' ') ) {
                    alt31=1;
                }


                switch (alt31) {
            	case 1 :
            	    // InternalRosSystemLexer.g:
            	    {
            	    if ( (input.LA(1)>='\t' && input.LA(1)<='\n')||input.LA(1)=='\r'||input.LA(1)==' ' ) {
            	        input.consume();

            	    }
            	    else {
            	        MismatchedSetException mse = new MismatchedSetException(null,input);
            	        recover(mse);
            	        throw mse;}


            	    }
            	    break;

            	default :
            	    if ( cnt31 >= 1 ) break loop31;
                        EarlyExitException eee =
                            new EarlyExitException(31, input);
                        throw eee;
                }
                cnt31++;
            } while (true);


            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_WS"

    // $ANTLR start "RULE_ANY_OTHER"
    public final void mRULE_ANY_OTHER() throws RecognitionException {
        try {
            int _type = RULE_ANY_OTHER;
            int _channel = DEFAULT_TOKEN_CHANNEL;
            // InternalRosSystemLexer.g:208:16: ( . )
            // InternalRosSystemLexer.g:208:18: .
            {
            matchAny(); 

            }

            state.type = _type;
            state.channel = _channel;
        }
        finally {
        }
    }
    // $ANTLR end "RULE_ANY_OTHER"

    public void mTokens() throws RecognitionException {
        // InternalRosSystemLexer.g:1:8: ( RelativeNamespace | PrivateNamespace | LaunchArguments | GlobalNamespace | ParameterAny | Connections | Interfaces | Parameters | SubSystems | Namespace | Processes | GraphName | FromFile | Default | Duration | Feedback | Threads | Boolean | Integer | Float32 | Float64 | Message | Param | Service | Base64 | Double | Header | String | Struct | Action | Nodes | Result | Slots | String_1 | Uint16 | Uint32 | Uint64 | Value_1 | Array | From | Int16 | Int32 | Int64 | Pub | Sub | Type_1 | Uint8 | Value | Date | List | Ac | As | Bool | Byte | Char | Goal | Int8 | Name | Node | Sc | Ss | Time | Type | Any | Ns | LessThanSignEqualsSign | Comma | HyphenMinus | FullStop | Colon | CommercialAt | LeftSquareBracket | RightSquareBracket | LeftCurlyBracket | RightCurlyBracket | RULE_BINARY | RULE_BOOLEAN | RULE_DOUBLE | RULE_DECINT | RULE_DATE_TIME | RULE_MESSAGE_ASIGMENT | RULE_SL_COMMENT | RULE_ROS_CONVENTION_A | RULE_ROS_CONVENTION_PARAM | RULE_ID | RULE_INT | RULE_STRING | RULE_ML_COMMENT | RULE_WS | RULE_ANY_OTHER )
        int alt32=90;
        alt32 = dfa32.predict(input);
        switch (alt32) {
            case 1 :
                // InternalRosSystemLexer.g:1:10: RelativeNamespace
                {
                mRelativeNamespace(); 

                }
                break;
            case 2 :
                // InternalRosSystemLexer.g:1:28: PrivateNamespace
                {
                mPrivateNamespace(); 

                }
                break;
            case 3 :
                // InternalRosSystemLexer.g:1:45: LaunchArguments
                {
                mLaunchArguments(); 

                }
                break;
            case 4 :
                // InternalRosSystemLexer.g:1:61: GlobalNamespace
                {
                mGlobalNamespace(); 

                }
                break;
            case 5 :
                // InternalRosSystemLexer.g:1:77: ParameterAny
                {
                mParameterAny(); 

                }
                break;
            case 6 :
                // InternalRosSystemLexer.g:1:90: Connections
                {
                mConnections(); 

                }
                break;
            case 7 :
                // InternalRosSystemLexer.g:1:102: Interfaces
                {
                mInterfaces(); 

                }
                break;
            case 8 :
                // InternalRosSystemLexer.g:1:113: Parameters
                {
                mParameters(); 

                }
                break;
            case 9 :
                // InternalRosSystemLexer.g:1:124: SubSystems
                {
                mSubSystems(); 

                }
                break;
            case 10 :
                // InternalRosSystemLexer.g:1:135: Namespace
                {
                mNamespace(); 

                }
                break;
            case 11 :
                // InternalRosSystemLexer.g:1:145: Processes
                {
                mProcesses(); 

                }
                break;
            case 12 :
                // InternalRosSystemLexer.g:1:155: GraphName
                {
                mGraphName(); 

                }
                break;
            case 13 :
                // InternalRosSystemLexer.g:1:165: FromFile
                {
                mFromFile(); 

                }
                break;
            case 14 :
                // InternalRosSystemLexer.g:1:174: Default
                {
                mDefault(); 

                }
                break;
            case 15 :
                // InternalRosSystemLexer.g:1:182: Duration
                {
                mDuration(); 

                }
                break;
            case 16 :
                // InternalRosSystemLexer.g:1:191: Feedback
                {
                mFeedback(); 

                }
                break;
            case 17 :
                // InternalRosSystemLexer.g:1:200: Threads
                {
                mThreads(); 

                }
                break;
            case 18 :
                // InternalRosSystemLexer.g:1:208: Boolean
                {
                mBoolean(); 

                }
                break;
            case 19 :
                // InternalRosSystemLexer.g:1:216: Integer
                {
                mInteger(); 

                }
                break;
            case 20 :
                // InternalRosSystemLexer.g:1:224: Float32
                {
                mFloat32(); 

                }
                break;
            case 21 :
                // InternalRosSystemLexer.g:1:232: Float64
                {
                mFloat64(); 

                }
                break;
            case 22 :
                // InternalRosSystemLexer.g:1:240: Message
                {
                mMessage(); 

                }
                break;
            case 23 :
                // InternalRosSystemLexer.g:1:248: Param
                {
                mParam(); 

                }
                break;
            case 24 :
                // InternalRosSystemLexer.g:1:254: Service
                {
                mService(); 

                }
                break;
            case 25 :
                // InternalRosSystemLexer.g:1:262: Base64
                {
                mBase64(); 

                }
                break;
            case 26 :
                // InternalRosSystemLexer.g:1:269: Double
                {
                mDouble(); 

                }
                break;
            case 27 :
                // InternalRosSystemLexer.g:1:276: Header
                {
                mHeader(); 

                }
                break;
            case 28 :
                // InternalRosSystemLexer.g:1:283: String
                {
                mString(); 

                }
                break;
            case 29 :
                // InternalRosSystemLexer.g:1:290: Struct
                {
                mStruct(); 

                }
                break;
            case 30 :
                // InternalRosSystemLexer.g:1:297: Action
                {
                mAction(); 

                }
                break;
            case 31 :
                // InternalRosSystemLexer.g:1:304: Nodes
                {
                mNodes(); 

                }
                break;
            case 32 :
                // InternalRosSystemLexer.g:1:310: Result
                {
                mResult(); 

                }
                break;
            case 33 :
                // InternalRosSystemLexer.g:1:317: Slots
                {
                mSlots(); 

                }
                break;
            case 34 :
                // InternalRosSystemLexer.g:1:323: String_1
                {
                mString_1(); 

                }
                break;
            case 35 :
                // InternalRosSystemLexer.g:1:332: Uint16
                {
                mUint16(); 

                }
                break;
            case 36 :
                // InternalRosSystemLexer.g:1:339: Uint32
                {
                mUint32(); 

                }
                break;
            case 37 :
                // InternalRosSystemLexer.g:1:346: Uint64
                {
                mUint64(); 

                }
                break;
            case 38 :
                // InternalRosSystemLexer.g:1:353: Value_1
                {
                mValue_1(); 

                }
                break;
            case 39 :
                // InternalRosSystemLexer.g:1:361: Array
                {
                mArray(); 

                }
                break;
            case 40 :
                // InternalRosSystemLexer.g:1:367: From
                {
                mFrom(); 

                }
                break;
            case 41 :
                // InternalRosSystemLexer.g:1:372: Int16
                {
                mInt16(); 

                }
                break;
            case 42 :
                // InternalRosSystemLexer.g:1:378: Int32
                {
                mInt32(); 

                }
                break;
            case 43 :
                // InternalRosSystemLexer.g:1:384: Int64
                {
                mInt64(); 

                }
                break;
            case 44 :
                // InternalRosSystemLexer.g:1:390: Pub
                {
                mPub(); 

                }
                break;
            case 45 :
                // InternalRosSystemLexer.g:1:394: Sub
                {
                mSub(); 

                }
                break;
            case 46 :
                // InternalRosSystemLexer.g:1:398: Type_1
                {
                mType_1(); 

                }
                break;
            case 47 :
                // InternalRosSystemLexer.g:1:405: Uint8
                {
                mUint8(); 

                }
                break;
            case 48 :
                // InternalRosSystemLexer.g:1:411: Value
                {
                mValue(); 

                }
                break;
            case 49 :
                // InternalRosSystemLexer.g:1:417: Date
                {
                mDate(); 

                }
                break;
            case 50 :
                // InternalRosSystemLexer.g:1:422: List
                {
                mList(); 

                }
                break;
            case 51 :
                // InternalRosSystemLexer.g:1:427: Ac
                {
                mAc(); 

                }
                break;
            case 52 :
                // InternalRosSystemLexer.g:1:430: As
                {
                mAs(); 

                }
                break;
            case 53 :
                // InternalRosSystemLexer.g:1:433: Bool
                {
                mBool(); 

                }
                break;
            case 54 :
                // InternalRosSystemLexer.g:1:438: Byte
                {
                mByte(); 

                }
                break;
            case 55 :
                // InternalRosSystemLexer.g:1:443: Char
                {
                mChar(); 

                }
                break;
            case 56 :
                // InternalRosSystemLexer.g:1:448: Goal
                {
                mGoal(); 

                }
                break;
            case 57 :
                // InternalRosSystemLexer.g:1:453: Int8
                {
                mInt8(); 

                }
                break;
            case 58 :
                // InternalRosSystemLexer.g:1:458: Name
                {
                mName(); 

                }
                break;
            case 59 :
                // InternalRosSystemLexer.g:1:463: Node
                {
                mNode(); 

                }
                break;
            case 60 :
                // InternalRosSystemLexer.g:1:468: Sc
                {
                mSc(); 

                }
                break;
            case 61 :
                // InternalRosSystemLexer.g:1:471: Ss
                {
                mSs(); 

                }
                break;
            case 62 :
                // InternalRosSystemLexer.g:1:474: Time
                {
                mTime(); 

                }
                break;
            case 63 :
                // InternalRosSystemLexer.g:1:479: Type
                {
                mType(); 

                }
                break;
            case 64 :
                // InternalRosSystemLexer.g:1:484: Any
                {
                mAny(); 

                }
                break;
            case 65 :
                // InternalRosSystemLexer.g:1:488: Ns
                {
                mNs(); 

                }
                break;
            case 66 :
                // InternalRosSystemLexer.g:1:491: LessThanSignEqualsSign
                {
                mLessThanSignEqualsSign(); 

                }
                break;
            case 67 :
                // InternalRosSystemLexer.g:1:514: Comma
                {
                mComma(); 

                }
                break;
            case 68 :
                // InternalRosSystemLexer.g:1:520: HyphenMinus
                {
                mHyphenMinus(); 

                }
                break;
            case 69 :
                // InternalRosSystemLexer.g:1:532: FullStop
                {
                mFullStop(); 

                }
                break;
            case 70 :
                // InternalRosSystemLexer.g:1:541: Colon
                {
                mColon(); 

                }
                break;
            case 71 :
                // InternalRosSystemLexer.g:1:547: CommercialAt
                {
                mCommercialAt(); 

                }
                break;
            case 72 :
                // InternalRosSystemLexer.g:1:560: LeftSquareBracket
                {
                mLeftSquareBracket(); 

                }
                break;
            case 73 :
                // InternalRosSystemLexer.g:1:578: RightSquareBracket
                {
                mRightSquareBracket(); 

                }
                break;
            case 74 :
                // InternalRosSystemLexer.g:1:597: LeftCurlyBracket
                {
                mLeftCurlyBracket(); 

                }
                break;
            case 75 :
                // InternalRosSystemLexer.g:1:614: RightCurlyBracket
                {
                mRightCurlyBracket(); 

                }
                break;
            case 76 :
                // InternalRosSystemLexer.g:1:632: RULE_BINARY
                {
                mRULE_BINARY(); 

                }
                break;
            case 77 :
                // InternalRosSystemLexer.g:1:644: RULE_BOOLEAN
                {
                mRULE_BOOLEAN(); 

                }
                break;
            case 78 :
                // InternalRosSystemLexer.g:1:657: RULE_DOUBLE
                {
                mRULE_DOUBLE(); 

                }
                break;
            case 79 :
                // InternalRosSystemLexer.g:1:669: RULE_DECINT
                {
                mRULE_DECINT(); 

                }
                break;
            case 80 :
                // InternalRosSystemLexer.g:1:681: RULE_DATE_TIME
                {
                mRULE_DATE_TIME(); 

                }
                break;
            case 81 :
                // InternalRosSystemLexer.g:1:696: RULE_MESSAGE_ASIGMENT
                {
                mRULE_MESSAGE_ASIGMENT(); 

                }
                break;
            case 82 :
                // InternalRosSystemLexer.g:1:718: RULE_SL_COMMENT
                {
                mRULE_SL_COMMENT(); 

                }
                break;
            case 83 :
                // InternalRosSystemLexer.g:1:734: RULE_ROS_CONVENTION_A
                {
                mRULE_ROS_CONVENTION_A(); 

                }
                break;
            case 84 :
                // InternalRosSystemLexer.g:1:756: RULE_ROS_CONVENTION_PARAM
                {
                mRULE_ROS_CONVENTION_PARAM(); 

                }
                break;
            case 85 :
                // InternalRosSystemLexer.g:1:782: RULE_ID
                {
                mRULE_ID(); 

                }
                break;
            case 86 :
                // InternalRosSystemLexer.g:1:790: RULE_INT
                {
                mRULE_INT(); 

                }
                break;
            case 87 :
                // InternalRosSystemLexer.g:1:799: RULE_STRING
                {
                mRULE_STRING(); 

                }
                break;
            case 88 :
                // InternalRosSystemLexer.g:1:811: RULE_ML_COMMENT
                {
                mRULE_ML_COMMENT(); 

                }
                break;
            case 89 :
                // InternalRosSystemLexer.g:1:827: RULE_WS
                {
                mRULE_WS(); 

                }
                break;
            case 90 :
                // InternalRosSystemLexer.g:1:835: RULE_ANY_OTHER
                {
                mRULE_ANY_OTHER(); 

                }
                break;

        }

    }


    protected DFA12 dfa12 = new DFA12(this);
    protected DFA32 dfa32 = new DFA32(this);
    static final String DFA12_eotS =
        "\1\uffff\1\5\1\uffff\2\5\1\uffff\2\5";
    static final String DFA12_eofS =
        "\10\uffff";
    static final String DFA12_minS =
        "\1\56\1\60\1\uffff\2\60\1\uffff\2\60";
    static final String DFA12_maxS =
        "\2\145\1\uffff\2\145\1\uffff\2\145";
    static final String DFA12_acceptS =
        "\2\uffff\1\2\2\uffff\1\1\2\uffff";
    static final String DFA12_specialS =
        "\10\uffff}>";
    static final String[] DFA12_transitionS = {
            "\1\1\26\uffff\1\2\37\uffff\1\2",
            "\1\3\11\4\13\uffff\1\2\37\uffff\1\2",
            "",
            "\1\3\11\4\13\uffff\1\2\37\uffff\1\2",
            "\1\6\11\7\13\uffff\1\2\37\uffff\1\2",
            "",
            "\1\6\11\7\13\uffff\1\2\37\uffff\1\2",
            "\1\6\11\7\13\uffff\1\2\37\uffff\1\2"
    };

    static final short[] DFA12_eot = DFA.unpackEncodedString(DFA12_eotS);
    static final short[] DFA12_eof = DFA.unpackEncodedString(DFA12_eofS);
    static final char[] DFA12_min = DFA.unpackEncodedStringToUnsignedChars(DFA12_minS);
    static final char[] DFA12_max = DFA.unpackEncodedStringToUnsignedChars(DFA12_maxS);
    static final short[] DFA12_accept = DFA.unpackEncodedString(DFA12_acceptS);
    static final short[] DFA12_special = DFA.unpackEncodedString(DFA12_specialS);
    static final short[][] DFA12_transition;

    static {
        int numStates = DFA12_transitionS.length;
        DFA12_transition = new short[numStates][];
        for (int i=0; i<numStates; i++) {
            DFA12_transition[i] = DFA.unpackEncodedString(DFA12_transitionS[i]);
        }
    }

    class DFA12 extends DFA {

        public DFA12(BaseRecognizer recognizer) {
            this.recognizer = recognizer;
            this.decisionNumber = 12;
            this.eot = DFA12_eot;
            this.eof = DFA12_eof;
            this.min = DFA12_min;
            this.max = DFA12_max;
            this.accept = DFA12_accept;
            this.special = DFA12_special;
            this.transition = DFA12_transition;
        }
        public String getDescription() {
            return "170:45: ( '.' ( RULE_DECINT )* | ( '.' ( RULE_DIGIT )* )? ( 'E' | 'e' ) ( '-' | '+' )? ( RULE_DIGIT )* )";
        }
    }
    static final String DFA32_eotS =
        "\1\57\32\65\1\62\1\uffff\1\154\1\155\6\uffff\2\166\1\153\1\166\1\62\1\65\2\62\1\uffff\1\62\1\uffff\1\62\2\uffff\2\65\2\uffff\61\65\2\uffff\1\166\12\uffff\1\u00ba\1\uffff\1\166\1\153\1\166\1\65\2\uffff\1\u00bd\2\uffff\1\u00bd\4\uffff\20\65\2\uffff\2\65\1\uffff\23\65\2\uffff\4\65\1\u00ee\4\65\1\166\1\u00ba\1\uffff\1\166\3\uffff\7\65\1\u00fc\4\65\1\u0101\2\65\1\uffff\1\65\1\uffff\3\65\1\u0109\1\u010b\7\65\1\u0115\1\u0116\1\u0117\5\65\1\u011d\10\65\1\uffff\1\u0129\1\u012a\1\u012b\1\u012c\1\u00ba\1\166\7\65\1\uffff\1\65\1\u0137\1\u0138\1\u0139\1\uffff\7\65\1\uffff\1\65\1\uffff\1\65\1\uffff\2\65\1\u0117\3\65\4\uffff\5\65\1\uffff\10\65\1\u0157\1\u0159\1\u015a\4\uffff\1\u00ba\1\uffff\10\65\3\uffff\1\65\1\uffff\3\65\1\uffff\1\u0167\1\65\1\uffff\10\65\1\u0171\2\65\1\u0174\1\u0175\1\u0176\1\u0177\1\u0178\1\u0179\1\u017a\1\u017b\1\u017c\4\uffff\13\65\1\u0188\1\uffff\3\65\1\u018c\1\u018d\3\65\1\u0191\1\uffff\1\u0192\1\u0193\11\uffff\13\65\1\uffff\2\65\1\u01a1\3\uffff\1\u01a2\4\uffff\5\65\1\u01a8\6\65\3\uffff\5\65\1\uffff\3\65\1\uffff\1\65\1\uffff\6\65\3\uffff\2\65\1\u01c0\2\65\1\uffff\2\65\1\uffff\11\65\1\u01ce\1\65\1\u01d0\2\uffff\1\u01d1\2\uffff";
    static final String DFA32_eofS =
        "\u01d2\uffff";
    static final String DFA32_minS =
        "\1\0\32\57\1\75\1\uffff\1\56\1\55\6\uffff\2\56\1\57\1\56\1\101\1\57\2\0\1\uffff\1\42\1\uffff\1\42\2\uffff\2\57\2\uffff\17\57\2\55\25\57\2\55\11\57\2\uffff\1\56\12\uffff\1\56\1\uffff\1\56\1\57\1\56\1\57\2\0\1\57\2\0\1\57\4\uffff\13\57\2\55\3\57\2\uffff\2\57\1\uffff\23\57\2\uffff\11\57\2\56\1\uffff\1\56\1\0\1\uffff\1\0\17\57\1\uffff\1\57\1\uffff\35\57\1\uffff\4\57\2\55\7\57\1\uffff\4\57\1\uffff\1\55\6\57\1\uffff\1\57\1\uffff\1\57\1\uffff\6\57\4\uffff\5\57\1\uffff\13\57\4\uffff\1\56\1\uffff\10\57\3\uffff\1\57\1\uffff\3\57\1\uffff\2\57\1\uffff\24\57\4\uffff\14\57\1\uffff\11\57\1\uffff\2\57\11\uffff\13\57\1\uffff\3\57\3\uffff\1\57\4\uffff\14\57\3\uffff\5\57\1\uffff\3\57\1\uffff\1\57\1\uffff\6\57\3\uffff\5\57\1\uffff\2\57\1\uffff\14\57\2\uffff\1\57\2\uffff";
    static final String DFA32_maxS =
        "\1\uffff\32\172\1\75\1\uffff\2\145\6\uffff\2\145\1\172\1\145\2\172\2\uffff\1\uffff\1\172\1\uffff\1\47\2\uffff\2\172\2\uffff\61\172\2\uffff\1\145\12\uffff\1\145\1\uffff\1\145\1\172\1\145\1\172\2\uffff\1\75\2\uffff\1\75\4\uffff\20\172\2\uffff\2\172\1\uffff\23\172\2\uffff\11\172\2\145\1\uffff\1\145\1\uffff\1\uffff\1\uffff\17\172\1\uffff\1\172\1\uffff\35\172\1\uffff\4\172\2\145\7\172\1\uffff\4\172\1\uffff\7\172\1\uffff\1\172\1\uffff\1\172\1\uffff\6\172\4\uffff\5\172\1\uffff\13\172\4\uffff\1\145\1\uffff\10\172\3\uffff\1\172\1\uffff\3\172\1\uffff\2\172\1\uffff\24\172\4\uffff\14\172\1\uffff\11\172\1\uffff\2\172\11\uffff\13\172\1\uffff\3\172\3\uffff\1\172\4\uffff\14\172\3\uffff\5\172\1\uffff\3\172\1\uffff\1\172\1\uffff\6\172\3\uffff\5\172\1\uffff\2\172\1\uffff\14\172\2\uffff\1\172\2\uffff";
    static final String DFA32_acceptS =
        "\34\uffff\1\103\2\uffff\1\106\1\107\1\110\1\111\1\112\1\113\10\uffff\1\122\1\uffff\1\123\1\uffff\1\131\1\132\2\uffff\1\125\1\121\61\uffff\1\102\1\103\1\uffff\1\116\1\104\1\105\1\106\1\107\1\110\1\111\1\112\1\113\1\114\1\uffff\1\117\12\uffff\1\122\1\130\1\124\1\131\20\uffff\1\74\1\75\2\uffff\1\101\23\uffff\1\63\1\64\13\uffff\1\126\2\uffff\1\127\20\uffff\1\54\1\uffff\1\55\35\uffff\1\100\15\uffff\1\67\4\uffff\1\71\7\uffff\1\72\1\uffff\1\73\1\uffff\1\50\6\uffff\1\56\1\77\1\76\1\115\5\uffff\1\61\13\uffff\1\62\1\65\1\66\1\70\1\uffff\1\120\10\uffff\1\51\1\52\1\53\1\uffff\1\27\3\uffff\1\41\2\uffff\1\37\24\uffff\1\57\1\46\1\60\1\47\14\uffff\1\42\11\uffff\1\31\2\uffff\1\32\1\33\1\34\1\35\1\36\1\40\1\43\1\44\1\45\13\uffff\1\30\3\uffff\1\24\1\25\1\16\1\uffff\1\21\1\22\1\23\1\26\14\uffff\1\15\1\20\1\17\5\uffff\1\14\3\uffff\1\13\1\uffff\1\12\6\uffff\1\7\1\10\1\11\5\uffff\1\6\2\uffff\1\5\14\uffff\1\3\1\4\1\uffff\1\2\1\1";
    static final String DFA32_specialS =
        "\1\3\52\uffff\1\0\1\10\116\uffff\1\4\1\2\1\uffff\1\6\1\7\74\uffff\1\1\1\uffff\1\5\u0113\uffff}>";
    static final String[] DFA32_transitionS = {
            "\11\62\2\61\2\62\1\61\22\62\1\61\1\62\1\53\1\55\3\62\1\54\4\62\1\34\1\35\1\36\1\56\1\45\2\46\7\50\1\37\1\62\1\33\3\62\1\40\1\27\1\15\1\52\1\20\1\47\1\52\1\4\1\21\1\16\2\52\1\30\3\52\1\2\1\52\1\1\1\22\7\52\1\41\1\62\1\42\1\51\1\52\1\62\1\23\1\31\1\5\1\13\1\47\1\12\1\32\1\52\1\6\2\52\1\3\1\17\1\11\1\52\1\7\1\52\1\24\1\10\1\14\1\25\1\26\4\52\1\43\1\62\1\44\1\60\uff81\62",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\63\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\70\20\64\1\67\10\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\71\31\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\13\64\1\72\5\64\1\73\10\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\7\64\1\75\6\64\1\74\13\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\15\64\1\76\14\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\77\20\64\1\100\2\64\1\101\5\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\2\64\1\106\1\64\1\103\6\64\1\104\6\64\1\107\1\105\1\102\5\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\110\15\64\1\111\3\64\1\112\7\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\116\3\64\1\114\6\64\1\115\5\64\1\113\10\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\117\17\64\1\120\5\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\7\64\1\121\1\123\10\64\1\124\6\64\1\122\1\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\126\15\64\1\125\13\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\15\64\1\127\14\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\130\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\132\15\64\1\131\13\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\133\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\23\64\1\134\6\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\2\64\1\135\17\64\1\136\7\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\137\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\10\64\1\140\21\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\141\31\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\15\64\1\143\3\64\1\142\10\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\10\64\1\144\21\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\16\64\1\145\11\64\1\146\1\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\16\64\1\147\13\64",
            "\1\150",
            "",
            "\1\153\1\uffff\12\152\13\uffff\1\153\37\uffff\1\153",
            "\1\153\2\uffff\12\153\13\uffff\1\153\37\uffff\1\153",
            "",
            "",
            "",
            "",
            "",
            "",
            "\1\153\1\uffff\12\165\10\uffff\1\164\2\uffff\1\153\34\uffff\1\164\2\uffff\1\153",
            "\1\153\1\uffff\12\167\13\uffff\1\153\37\uffff\1\153",
            "\1\57\12\170\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\153\1\uffff\12\171\13\uffff\1\153\37\uffff\1\153",
            "\32\172\4\uffff\1\172\1\uffff\32\172",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\42\174\1\175\71\174\1\173\uffa3\174",
            "\47\177\1\u0080\64\177\1\176\uffa3\177",
            "",
            "\1\u0083\4\uffff\1\u0083\2\uffff\1\u0082\26\uffff\32\57\3\uffff\2\57\1\uffff\32\57",
            "",
            "\1\u0083\4\uffff\1\u0083",
            "",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\13\64\1\u0085\16\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\10\64\1\u0086\21\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\21\64\1\u0087\10\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\24\64\1\u0088\5\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\16\64\1\u0089\13\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u008a\31\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\15\64\1\u008b\14\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u008c\31\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\23\64\1\u008d\6\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\21\64\1\u008e\10\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\16\64\1\u008f\13\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\64\1\u0090\30\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\64\1\u0091\30\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\21\64\1\u0092\10\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\16\64\1\u0093\13\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\21\64\1\u0094\10\64",
            "\1\u0095\1\uffff\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\u0096\1\uffff\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\14\64\1\u0097\15\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\3\64\1\u0098\26\64",
            "\1\57\12\64\1\u0099\2\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\16\64\1\u009a\13\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u009b\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\16\64\1\u009c\13\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\13\64\1\u009d\16\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\5\64\1\u009e\24\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\21\64\1\u009f\10\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\21\64\1\u00a0\10\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\17\64\1\u00a1\12\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\14\64\1\u00a2\15\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\24\64\1\u00a3\5\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\16\64\1\u00a4\13\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\22\64\1\u00a5\7\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\23\64\1\u00a6\6\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\22\64\1\u00a7\7\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\24\64\1\u00a8\5\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\23\64\1\u00a9\6\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u00aa\31\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\21\64\1\u00ab\10\64",
            "\1\u00ad\1\uffff\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\23\64\1\u00ac\6\64",
            "\1\u00ae\1\uffff\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\22\64\1\u00af\7\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\15\64\1\u00b0\14\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\13\64\1\u00b1\16\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\21\64\1\u00b2\10\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\30\64\1\u00b3\1\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\22\64\1\u00b4\7\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\16\64\1\u00b5\13\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\23\64\1\u00b6\6\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u00b7\31\64",
            "",
            "",
            "\1\153\1\uffff\12\u00b8\13\uffff\1\153\37\uffff\1\153",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            "\1\153\1\uffff\12\u00b9\13\uffff\1\153\37\uffff\1\153",
            "",
            "\1\153\1\uffff\12\u00bb\13\uffff\1\153\37\uffff\1\153",
            "\1\57\12\170\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\153\1\uffff\12\171\13\uffff\1\153\37\uffff\1\153",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\0\u00bc",
            "\42\174\1\175\71\174\1\173\uffa3\174",
            "\1\u0083\15\uffff\1\66",
            "\0\u00be",
            "\47\177\1\u0080\64\177\1\176\uffa3\177",
            "\1\u0083\15\uffff\1\66",
            "",
            "",
            "",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u00bf\31\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\25\64\1\u00c0\4\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u00c1\31\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\15\64\1\u00c2\14\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\64\1\u00c3\30\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\17\64\1\u00c4\12\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\15\64\1\u00c5\14\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\21\64\1\u00c6\10\64",
            "\1\57\1\64\1\u00c8\1\64\1\u00c9\2\64\1\u00ca\1\64\1\u00cb\1\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u00c7\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u00cc\31\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\2\64\1\u00cd\27\64",
            "\1\u00ce\1\uffff\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\u00d0\1\uffff\1\57\12\64\3\uffff\1\66\3\uffff\22\64\1\u00cf\7\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\25\64\1\u00d1\4\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\23\64\1\u00d2\6\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\10\64\1\u00d3\21\64",
            "",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u00d4\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u00d5\25\64",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\14\64\1\u00d6\15\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\3\64\1\u00d7\26\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u00d8\31\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\22\64\1\u00d9\7\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u00da\31\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u00db\31\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u00dc\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u00dd\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u00de\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u00df\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\13\64\1\u00e0\16\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u00e1\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u00e2\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\22\64\1\u00e3\7\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\64\1\u00e4\30\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u00e5\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\3\64\1\u00e6\26\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\10\64\1\u00e7\13\64\1\u00e8\5\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\10\64\1\u00e9\21\64",
            "",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\24\64\1\u00ea\5\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\23\64\1\u00eb\6\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\24\64\1\u00ec\5\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u00ed\31\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\23\64\1\u00ef\6\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\13\64\1\u00f0\16\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u00f1\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\13\64\1\u00f2\16\64",
            "\1\153\1\uffff\12\u00b8\13\uffff\1\153\37\uffff\1\153",
            "\1\153\1\uffff\12\u00f3\13\uffff\1\153\37\uffff\1\153",
            "",
            "\1\153\1\uffff\12\u00f4\13\uffff\1\153\37\uffff\1\153",
            "\42\174\1\175\71\174\1\173\uffa3\174",
            "",
            "\47\177\1\u0080\64\177\1\176\uffa3\177",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\23\64\1\u00f5\6\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u00f6\31\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\14\64\1\u00f7\15\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\2\64\1\u00f8\27\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u00f9\31\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\7\64\1\u00fa\22\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u00fb\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\21\64\1\u00fd\10\64",
            "\1\57\6\64\1\u00fe\3\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\2\64\1\u00ff\7\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\4\64\1\u0100\5\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\14\64\1\u0102\15\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u0103\25\64",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\30\64\1\u0104\1\64",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\10\64\1\u0105\21\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\22\64\1\u0106\7\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\15\64\1\u0107\14\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\22\64\1\u0108\7\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\22\64\1\u010a\7\64",
            "\1\57\12\64\1\u010d\2\uffff\1\66\3\uffff\5\64\1\u010c\24\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\64\1\u010e\30\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\23\64\1\u010f\6\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u0110\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\24\64\1\u0111\5\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\23\64\1\u0112\6\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u0113\31\64",
            "\1\57\12\64\1\u0114\2\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u0118\25\64",
            "\1\57\6\64\1\u0119\3\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\6\64\1\u011a\23\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u011b\31\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\13\64\1\u011c\16\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u011e\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\15\64\1\u011f\14\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\2\64\1\u0120\27\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\16\64\1\u0121\13\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\13\64\1\u0122\16\64",
            "\1\57\1\64\1\u0123\1\64\1\u0124\2\64\1\u0125\1\64\1\u0126\1\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u0127\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\30\64\1\u0128\1\64",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\u012e\1\153\1\uffff\12\u012d\13\uffff\1\153\37\uffff\1\153",
            "\1\u012e\1\153\1\uffff\12\171\13\uffff\1\153\37\uffff\1\153",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\10\64\1\u012f\21\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\23\64\1\u0130\6\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u0131\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\7\64\1\u0132\22\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\13\64\1\u0133\16\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\15\64\1\u0134\14\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\2\64\1\u0135\27\64",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\5\64\1\u0136\24\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "",
            "\1\u013b\1\uffff\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u013a\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\22\64\1\u013c\7\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\22\64\1\u013d\7\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\2\64\1\u013e\27\64",
            "\1\57\12\64\1\u013f\2\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\6\64\1\u0140\23\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\17\64\1\u0141\12\64",
            "",
            "\1\57\12\64\1\u0142\2\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\10\64\1\u0143\21\64",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u0144\31\64",
            "\1\57\3\64\1\u0145\2\64\1\u0146\3\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\13\64\1\u0147\16\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\10\64\1\u0148\21\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\3\64\1\u0149\26\64",
            "",
            "",
            "",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u014a\31\64",
            "\1\57\4\64\1\u014b\5\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u014c\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\6\64\1\u014d\23\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u014e\25\64",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\21\64\1\u014f\10\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\6\64\1\u0150\23\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\23\64\1\u0151\6\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\15\64\1\u0152\14\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\23\64\1\u0153\6\64",
            "\1\57\6\64\1\u0154\3\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\2\64\1\u0155\7\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\4\64\1\u0156\5\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\1\u0158\2\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "",
            "",
            "",
            "",
            "\1\153\1\uffff\12\u012d\13\uffff\1\153\37\uffff\1\153",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\25\64\1\u015b\4\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u015c\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\23\64\1\u015d\6\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\1\u015e\31\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\15\64\1\u015f\14\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u0160\31\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\23\64\1\u0161\6\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u0162\31\64",
            "",
            "",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\23\64\1\u0163\6\64",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\22\64\1\u0164\7\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\23\64\1\u0165\6\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u0166\25\64",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u0168\31\64",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\13\64\1\u0169\16\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\2\64\1\u016a\27\64",
            "\1\57\2\64\1\u016b\7\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\4\64\1\u016c\5\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\23\64\1\u016d\6\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\16\64\1\u016e\13\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\22\64\1\u016f\7\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\15\64\1\u0170\14\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\21\64\1\u0172\10\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u0173\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "",
            "",
            "",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u017d\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\15\64\1\u017e\14\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u017f\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\21\64\1\u0180\10\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u0181\31\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\14\64\1\u0182\15\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\10\64\1\u0183\21\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\2\64\1\u0184\27\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u0185\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u0186\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u0187\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\2\64\1\u0189\27\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u018a\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\12\64\1\u018b\17\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\1\u018e\2\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\15\64\1\u018f\14\64",
            "\1\57\12\64\1\u0190\2\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\15\64\1\u0194\14\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u0195\31\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\21\64\1\u0196\10\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\6\64\1\u0197\23\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\14\64\1\u0198\15\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u0199\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\16\64\1\u019a\13\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u019b\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\21\64\1\u019c\10\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\22\64\1\u019d\7\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\14\64\1\u019e\15\64",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u019f\25\64",
            "\1\57\12\64\1\u01a0\2\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "",
            "",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "",
            "",
            "",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u01a3\31\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\14\64\1\u01a4\15\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\1\u01a5\31\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\24\64\1\u01a6\5\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u01a7\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\15\64\1\u01a9\14\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\22\64\1\u01aa\7\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\22\64\1\u01ab\7\64",
            "\1\57\12\64\1\u01ac\2\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\22\64\1\u01ad\7\64",
            "\1\57\12\64\1\u01ae\2\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "",
            "",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\14\64\1\u01af\15\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u01b0\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\15\64\1\u01b1\14\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\14\64\1\u01b2\15\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\22\64\1\u01b3\7\64",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\22\64\1\u01b4\7\64",
            "\1\57\12\64\1\u01b5\2\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\1\u01b6\2\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "",
            "\1\57\12\64\1\u01b7\2\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u01b8\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\22\64\1\u01b9\7\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\30\64\1\u01ba\1\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u01bb\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\17\64\1\u01bc\12\64",
            "\1\57\12\64\1\u01bd\2\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "",
            "",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\22\64\1\u01be\7\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\17\64\1\u01bf\12\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\15\64\1\u01c1\14\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u01c2\31\64",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\17\64\1\u01c3\12\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u01c4\31\64",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\23\64\1\u01c5\6\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\2\64\1\u01c6\27\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\1\u01c7\31\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\2\64\1\u01c8\27\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\22\64\1\u01c9\7\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u01ca\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\2\64\1\u01cb\27\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u01cc\25\64",
            "\1\57\12\64\1\u01cd\2\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\4\64\1\u01cf\25\64",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "",
            "",
            "\1\57\12\64\3\uffff\1\66\3\uffff\32\64\4\uffff\1\64\1\uffff\32\64",
            "",
            ""
    };

    static final short[] DFA32_eot = DFA.unpackEncodedString(DFA32_eotS);
    static final short[] DFA32_eof = DFA.unpackEncodedString(DFA32_eofS);
    static final char[] DFA32_min = DFA.unpackEncodedStringToUnsignedChars(DFA32_minS);
    static final char[] DFA32_max = DFA.unpackEncodedStringToUnsignedChars(DFA32_maxS);
    static final short[] DFA32_accept = DFA.unpackEncodedString(DFA32_acceptS);
    static final short[] DFA32_special = DFA.unpackEncodedString(DFA32_specialS);
    static final short[][] DFA32_transition;

    static {
        int numStates = DFA32_transitionS.length;
        DFA32_transition = new short[numStates][];
        for (int i=0; i<numStates; i++) {
            DFA32_transition[i] = DFA.unpackEncodedString(DFA32_transitionS[i]);
        }
    }

    class DFA32 extends DFA {

        public DFA32(BaseRecognizer recognizer) {
            this.recognizer = recognizer;
            this.decisionNumber = 32;
            this.eot = DFA32_eot;
            this.eof = DFA32_eof;
            this.min = DFA32_min;
            this.max = DFA32_max;
            this.accept = DFA32_accept;
            this.special = DFA32_special;
            this.transition = DFA32_transition;
        }
        public String getDescription() {
            return "1:1: Tokens : ( RelativeNamespace | PrivateNamespace | LaunchArguments | GlobalNamespace | ParameterAny | Connections | Interfaces | Parameters | SubSystems | Namespace | Processes | GraphName | FromFile | Default | Duration | Feedback | Threads | Boolean | Integer | Float32 | Float64 | Message | Param | Service | Base64 | Double | Header | String | Struct | Action | Nodes | Result | Slots | String_1 | Uint16 | Uint32 | Uint64 | Value_1 | Array | From | Int16 | Int32 | Int64 | Pub | Sub | Type_1 | Uint8 | Value | Date | List | Ac | As | Bool | Byte | Char | Goal | Int8 | Name | Node | Sc | Ss | Time | Type | Any | Ns | LessThanSignEqualsSign | Comma | HyphenMinus | FullStop | Colon | CommercialAt | LeftSquareBracket | RightSquareBracket | LeftCurlyBracket | RightCurlyBracket | RULE_BINARY | RULE_BOOLEAN | RULE_DOUBLE | RULE_DECINT | RULE_DATE_TIME | RULE_MESSAGE_ASIGMENT | RULE_SL_COMMENT | RULE_ROS_CONVENTION_A | RULE_ROS_CONVENTION_PARAM | RULE_ID | RULE_INT | RULE_STRING | RULE_ML_COMMENT | RULE_WS | RULE_ANY_OTHER );";
        }
        public int specialStateTransition(int s, IntStream _input) throws NoViableAltException {
            IntStream input = _input;
        	int _s = s;
            switch ( s ) {
                    case 0 : 
                        int LA32_43 = input.LA(1);

                        s = -1;
                        if ( (LA32_43=='\\') ) {s = 123;}

                        else if ( ((LA32_43>='\u0000' && LA32_43<='!')||(LA32_43>='#' && LA32_43<='[')||(LA32_43>=']' && LA32_43<='\uFFFF')) ) {s = 124;}

                        else if ( (LA32_43=='\"') ) {s = 125;}

                        else s = 50;

                        if ( s>=0 ) return s;
                        break;
                    case 1 : 
                        int LA32_188 = input.LA(1);

                        s = -1;
                        if ( (LA32_188=='\"') ) {s = 125;}

                        else if ( (LA32_188=='\\') ) {s = 123;}

                        else if ( ((LA32_188>='\u0000' && LA32_188<='!')||(LA32_188>='#' && LA32_188<='[')||(LA32_188>=']' && LA32_188<='\uFFFF')) ) {s = 124;}

                        if ( s>=0 ) return s;
                        break;
                    case 2 : 
                        int LA32_124 = input.LA(1);

                        s = -1;
                        if ( (LA32_124=='\"') ) {s = 125;}

                        else if ( (LA32_124=='\\') ) {s = 123;}

                        else if ( ((LA32_124>='\u0000' && LA32_124<='!')||(LA32_124>='#' && LA32_124<='[')||(LA32_124>=']' && LA32_124<='\uFFFF')) ) {s = 124;}

                        if ( s>=0 ) return s;
                        break;
                    case 3 : 
                        int LA32_0 = input.LA(1);

                        s = -1;
                        if ( (LA32_0=='R') ) {s = 1;}

                        else if ( (LA32_0=='P') ) {s = 2;}

                        else if ( (LA32_0=='l') ) {s = 3;}

                        else if ( (LA32_0=='G') ) {s = 4;}

                        else if ( (LA32_0=='c') ) {s = 5;}

                        else if ( (LA32_0=='i') ) {s = 6;}

                        else if ( (LA32_0=='p') ) {s = 7;}

                        else if ( (LA32_0=='s') ) {s = 8;}

                        else if ( (LA32_0=='n') ) {s = 9;}

                        else if ( (LA32_0=='f') ) {s = 10;}

                        else if ( (LA32_0=='d') ) {s = 11;}

                        else if ( (LA32_0=='t') ) {s = 12;}

                        else if ( (LA32_0=='B') ) {s = 13;}

                        else if ( (LA32_0=='I') ) {s = 14;}

                        else if ( (LA32_0=='m') ) {s = 15;}

                        else if ( (LA32_0=='D') ) {s = 16;}

                        else if ( (LA32_0=='H') ) {s = 17;}

                        else if ( (LA32_0=='S') ) {s = 18;}

                        else if ( (LA32_0=='a') ) {s = 19;}

                        else if ( (LA32_0=='r') ) {s = 20;}

                        else if ( (LA32_0=='u') ) {s = 21;}

                        else if ( (LA32_0=='v') ) {s = 22;}

                        else if ( (LA32_0=='A') ) {s = 23;}

                        else if ( (LA32_0=='L') ) {s = 24;}

                        else if ( (LA32_0=='b') ) {s = 25;}

                        else if ( (LA32_0=='g') ) {s = 26;}

                        else if ( (LA32_0=='<') ) {s = 27;}

                        else if ( (LA32_0==',') ) {s = 28;}

                        else if ( (LA32_0=='-') ) {s = 29;}

                        else if ( (LA32_0=='.') ) {s = 30;}

                        else if ( (LA32_0==':') ) {s = 31;}

                        else if ( (LA32_0=='@') ) {s = 32;}

                        else if ( (LA32_0=='[') ) {s = 33;}

                        else if ( (LA32_0==']') ) {s = 34;}

                        else if ( (LA32_0=='{') ) {s = 35;}

                        else if ( (LA32_0=='}') ) {s = 36;}

                        else if ( (LA32_0=='0') ) {s = 37;}

                        else if ( ((LA32_0>='1' && LA32_0<='2')) ) {s = 38;}

                        else if ( (LA32_0=='E'||LA32_0=='e') ) {s = 39;}

                        else if ( ((LA32_0>='3' && LA32_0<='9')) ) {s = 40;}

                        else if ( (LA32_0=='^') ) {s = 41;}

                        else if ( (LA32_0=='C'||LA32_0=='F'||(LA32_0>='J' && LA32_0<='K')||(LA32_0>='M' && LA32_0<='O')||LA32_0=='Q'||(LA32_0>='T' && LA32_0<='Z')||LA32_0=='_'||LA32_0=='h'||(LA32_0>='j' && LA32_0<='k')||LA32_0=='o'||LA32_0=='q'||(LA32_0>='w' && LA32_0<='z')) ) {s = 42;}

                        else if ( (LA32_0=='\"') ) {s = 43;}

                        else if ( (LA32_0=='\'') ) {s = 44;}

                        else if ( (LA32_0=='#') ) {s = 45;}

                        else if ( (LA32_0=='/') ) {s = 46;}

                        else if ( (LA32_0=='~') ) {s = 48;}

                        else if ( ((LA32_0>='\t' && LA32_0<='\n')||LA32_0=='\r'||LA32_0==' ') ) {s = 49;}

                        else if ( ((LA32_0>='\u0000' && LA32_0<='\b')||(LA32_0>='\u000B' && LA32_0<='\f')||(LA32_0>='\u000E' && LA32_0<='\u001F')||LA32_0=='!'||(LA32_0>='$' && LA32_0<='&')||(LA32_0>='(' && LA32_0<='+')||LA32_0==';'||(LA32_0>='=' && LA32_0<='?')||LA32_0=='\\'||LA32_0=='`'||LA32_0=='|'||(LA32_0>='\u007F' && LA32_0<='\uFFFF')) ) {s = 50;}

                        else s = 47;

                        if ( s>=0 ) return s;
                        break;
                    case 4 : 
                        int LA32_123 = input.LA(1);

                        s = -1;
                        if ( ((LA32_123>='\u0000' && LA32_123<='\uFFFF')) ) {s = 188;}

                        if ( s>=0 ) return s;
                        break;
                    case 5 : 
                        int LA32_190 = input.LA(1);

                        s = -1;
                        if ( (LA32_190=='\'') ) {s = 128;}

                        else if ( (LA32_190=='\\') ) {s = 126;}

                        else if ( ((LA32_190>='\u0000' && LA32_190<='&')||(LA32_190>='(' && LA32_190<='[')||(LA32_190>=']' && LA32_190<='\uFFFF')) ) {s = 127;}

                        if ( s>=0 ) return s;
                        break;
                    case 6 : 
                        int LA32_126 = input.LA(1);

                        s = -1;
                        if ( ((LA32_126>='\u0000' && LA32_126<='\uFFFF')) ) {s = 190;}

                        if ( s>=0 ) return s;
                        break;
                    case 7 : 
                        int LA32_127 = input.LA(1);

                        s = -1;
                        if ( (LA32_127=='\'') ) {s = 128;}

                        else if ( (LA32_127=='\\') ) {s = 126;}

                        else if ( ((LA32_127>='\u0000' && LA32_127<='&')||(LA32_127>='(' && LA32_127<='[')||(LA32_127>=']' && LA32_127<='\uFFFF')) ) {s = 127;}

                        if ( s>=0 ) return s;
                        break;
                    case 8 : 
                        int LA32_44 = input.LA(1);

                        s = -1;
                        if ( (LA32_44=='\\') ) {s = 126;}

                        else if ( ((LA32_44>='\u0000' && LA32_44<='&')||(LA32_44>='(' && LA32_44<='[')||(LA32_44>=']' && LA32_44<='\uFFFF')) ) {s = 127;}

                        else if ( (LA32_44=='\'') ) {s = 128;}

                        else s = 50;

                        if ( s>=0 ) return s;
                        break;
            }
            NoViableAltException nvae =
                new NoViableAltException(getDescription(), 32, _s, input);
            error(nvae);
            throw nvae;
        }
    }
 

}