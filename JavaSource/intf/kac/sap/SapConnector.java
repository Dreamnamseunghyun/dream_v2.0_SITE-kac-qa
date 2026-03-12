package intf.kac.sap;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.log4j.Logger;

import com.sap.conn.jco.JCoDestination;
import com.sap.conn.jco.JCoDestinationManager;
import com.sap.conn.jco.JCoException;
import com.sap.conn.jco.JCoFunction;
import com.sap.conn.jco.JCoRecordMetaData;
import com.sap.conn.jco.JCoStructure;
import com.sap.conn.jco.ext.DataProviderException;
import com.sap.conn.jco.ext.DestinationDataEventListener;
import com.sap.conn.jco.ext.DestinationDataProvider;

import common.bean.MwareConfig;
import common.util.DateUtil;

/**
* This is the example that SAP should have delivered It keeps the system name
* etc in a file but not the user and password
*
* It will call a RFC function to create an idoc and print out the returned data
*
* Create a file called ABAP_AS.jcoDestination as below
* jco.client.lang=<language>
* jco.client.client=<client>
* jco.client.sysnr=<system number>
* jco.client.ashost=<hostname>
*
* Enter the required values starting lines: 158,185,196

* Install sapjco3,

* set environment variables: classpath, lib_path and path

* Compile with : javac iDocTest.java

* Run with command java iDocTest
*/


public class SapConnector {

    static String ABAP_AS = "ABAP_AS";

	private static final Logger logger = Logger.getLogger(SapConnector.class);
    
    public static class MyDestinationDataProvider implements DestinationDataProvider {

        private DestinationDataEventListener eL;
        private HashMap<String, Properties> secureDBStorage = new HashMap<String, Properties>();

        public Properties getDestinationProperties(String destinationName) {
            try {
                //read the destination from DB
                Properties p = secureDBStorage.get(destinationName);

                if (p != null && p.isEmpty()) {
                    //check if all is correct, for example
                    throw new DataProviderException(DataProviderException.Reason.INVALID_CONFIGURATION, "destination configuration is incorrect", null);
                }
                
                return p;

            } catch (RuntimeException re) {
                throw new DataProviderException(DataProviderException.Reason.INTERNAL_ERROR, re);
            }
        }

        //An implementation supporting events has to retain the eventListener instance provided
        //by the JCo runtime. This listener instance shall be used to notify the JCo runtime
        //about all changes in destination configurations.
        public void setDestinationDataEventListener(DestinationDataEventListener eventListener) {
            this.eL = eventListener;
        }

        public boolean supportsEvents() {
            return true;
        }

        //implementation that saves the properties in a very secure way
        public void changeProperties(String destName, Properties properties) {
            synchronized (secureDBStorage) {
                if (properties == null) {
                    if (secureDBStorage.remove(destName) != null) {
                        eL.deleted(destName);
                    }
                } else {
                    secureDBStorage.put(destName, properties);
                    eL.updated(destName); // create or updated
                }
            }
        }
    } // end of MyDestinationDataProvider

    public static Properties getDestinationPropertiesFromUI() {

        Properties userProperties;
        Properties sapProperties;
        String JCO_CLIENT;
        String JCO_LANG;
        String JCO_SYSNR;
        String JCO_HOST;

        sapProperties = new Properties();
        userProperties = new Properties();

        userProperties.setProperty(DestinationDataProvider.JCO_ASHOST, MwareConfig.getJcoAshost()); //SAP Application Server (10.10.10.10)
        userProperties.setProperty(DestinationDataProvider.JCO_SYSNR, MwareConfig.getJcoSysnr()); //Instance Number (00)
        userProperties.setProperty(DestinationDataProvider.JCO_CLIENT, MwareConfig.getJcoClient()); //Client (330)
        userProperties.setProperty(DestinationDataProvider.JCO_LANG, MwareConfig.getJcoLang()); //Language (ko)

        userProperties.setProperty(DestinationDataProvider.JCO_USER, MwareConfig.getJcoUser()); //User (testUser)

        userProperties.setProperty(DestinationDataProvider.JCO_PASSWD, MwareConfig.getJcoPasswd()); //Password (Password)

        return userProperties;

    }

    public static Map connect(String destName, String functionName) throws JCoException {
        
    	SapConnector.MyDestinationDataProvider myProvider = new MyDestinationDataProvider();

        try {
        	if(!com.sap.conn.jco.ext.Environment.isDestinationDataProviderRegistered()) 
        		com.sap.conn.jco.ext.Environment.registerDestinationDataProvider(myProvider); //여기서 setDestinationDataEventListener 을 해준다.
        	
        } catch (IllegalStateException providerAlreadyRegisteredException) {
            //somebody else registered its implementation, 
            //stop the execution
            throw new Error(providerAlreadyRegisteredException);  
        }

        myProvider.changeProperties(destName, SapConnector.getDestinationPropertiesFromUI());

        JCoDestination destination = JCoDestinationManager.getDestination(destName);
        String result;
        
        try{
        	destination.ping();
        	logger.debug("================Attributes=================");
        	logger.debug(destination.getAttributes());
        	logger.debug("===========================================");
        }
        catch(Exception e){
        	com.sap.conn.jco.ext.Environment.unregisterDestinationDataProvider(myProvider);
        }
        finally
        {
        }

        // Declare function and check it exists
        JCoFunction function = destination.getRepository().getFunction(functionName);//"IDOC_INBOUND_SINGLE"
        if (function == null) {
            throw new RuntimeException("Function not found in SAP.");
        }
        
        Map map = new HashMap();
        
        map.put("function", function);
        map.put("destnation", destination);
        map.put("provider", myProvider);
        
        return map;
        
    }

    public static String ConvertToSDATA(JCoStructure data_in, JCoRecordMetaData meta_in) {
        String sdata = "";
        int count = 0;
        int Start = 0;
        int End = 0;
        int Len = 0;

        // Declare string builder as 1000 long and fill with spaces
        StringBuilder strB = new StringBuilder(" ");
        strB.setLength(1000);
        ClearString1000(strB, 1000);

        // Get field count in structure
        count = meta_in.getFieldCount();
        count = count - 1;

        for (int i = 0; i <= count; i++) {
            Len = meta_in.getLength(i);
            End = Start + Len;
            strB.insert(Start, data_in.getValue(i));
            Start = End++;
        }
        sdata = strB.toString();
        return sdata;
    }

    public static StringBuilder ClearString1000(StringBuilder str, int Len) {
        // Sets all characters to space
        for (int i = 1; i <= Len; i++) {
            str.insert(i, " ");
        }
        return str;
    }

    public static void main(String[] args) throws JCoException {

    	System.out.println("!!!!"+DateUtil.getDateTime("yyyy.MM.dd"));
    }

}