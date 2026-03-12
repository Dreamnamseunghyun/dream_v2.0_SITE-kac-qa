package common.util;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.spec.AlgorithmParameterSpec;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Base64;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.entity.mime.content.FileBody;
import org.apache.http.entity.mime.content.StringBody;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.client.HttpClients;
 
public class MultipartUtility {
    private static final String DEFAULT_ENCODING = "UTF-8";
     
    private String url;
    private MultipartEntityBuilder params;

    public MultipartUtility(String url){
        this.url = url;
         
        params = MultipartEntityBuilder.create();
        
    }

    public MultipartUtility addParam(Map<String, Object> param){
        return addParam(param, DEFAULT_ENCODING);
    }
     
    public MultipartUtility addParam(Map<String, Object> param, String encoding){
        for( Map.Entry<String, Object> e : param.entrySet() ){
            if (e.getValue() instanceof File) {
                addParam(e.getKey(), (File)e.getValue(), encoding);
            }else{
                addParam(e.getKey(), (String)e.getValue(), encoding);
            }
        }
        return this;
    }
     
    public MultipartUtility addParam(String name, String value){
        return addParam(name, value, DEFAULT_ENCODING);
    }
     
    public MultipartUtility addParam(String name, String value, String encoding){
        params.addPart(name, new StringBody(value, ContentType.create("text/plain", encoding)));
        return this;
    }
     
    public MultipartUtility addParam(String name, File file){
        return addParam(name, file, DEFAULT_ENCODING);
    }
     
    public MultipartUtility addParam(String name, File file, String encoding){
        if( file.exists() ){
            try{
                params.addPart(
                        name, 
                        new FileBody(file, ContentType.create("application/octet-stream"),
                        URLEncoder.encode(file.getName(), encoding)));
            }catch( Exception ex ){ ex.printStackTrace(); }
             
        }
         
        return this;
    }
 
    public String submit() throws Exception{
    	
    	HttpClientBuilder  http = HttpClients.custom();
    	
        StringBuffer result = new StringBuffer();
        
        try{
            HttpPost post = new HttpPost(url);
            post.setEntity(params.build());
 
            long stime = System.currentTimeMillis(); 
        	SimpleDateFormat dayTime = new SimpleDateFormat("yyyy-mm-dd hh:mm:ss");
        	String str = dayTime.format(new Date(stime));
        	
            CloseableHttpClient client = http.build(); // execute(post);
            CloseableHttpResponse response = client.execute(post);
            
            
            try{
                HttpEntity res = response.getEntity();
                BufferedReader br = new BufferedReader(
                                    new InputStreamReader(res.getContent(), Charset.forName("UTF-8")));
                 
                String buffer = null;
                
                String etr = dayTime.format(new Date(System.currentTimeMillis() ));
            	
            	
                while( (buffer=br.readLine())!=null ){
                    result.append(buffer).append("\r\n");
                }
                
                String etr2 = dayTime.format(new Date(System.currentTimeMillis() ));
            }finally{
                response.close();
            }
        }finally{
//            http. close();
        }
 
        return result.toString();
    }
     
    public static void main(String[] args) throws Exception {
        
        byte[] ivBytes = { 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00 };
        String secretKey   = "12345678901234567890123456789012"; //32bit
        
        byte[] textBytes = Base64.decodeBase64("GKBj9+l9tIjsUVdZQ4eZqQ==");
        //byte[] textBytes = str.getBytes("UTF-8");
        AlgorithmParameterSpec ivSpec = new IvParameterSpec(ivBytes);
        SecretKeySpec newKey = new SecretKeySpec(secretKey.getBytes("UTF-8"), "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.DECRYPT_MODE, newKey, ivSpec);
        System.out.println(new String(cipher.doFinal(textBytes), "UTF-8"));
        
    }
}
