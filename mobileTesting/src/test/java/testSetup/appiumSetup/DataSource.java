package testSetup.appiumSetup;

import org.testng.Reporter;
import testSetup.Base;

import java.io.*;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

public class DataSource extends Base{

    //THIS  CLASS IS FOR ADDING DATA FROM JENKINS

    public static Properties config;

    public static String getImplicitWait() {

        String iw = System.getProperty("implicitWait");

        if (iw == null || iw.isEmpty()) {

            return config.getProperty("implicitWait");
        }
        else{
            return iw;
        }
    }

    public static String getWait() {

        String w = System.getProperty("waitElement");

        if (w == null || w.isEmpty()) {
            return config.getProperty("waitElement");
        } else {
            return w;
        }
    }

    public static String getUDID() {

        String udid = System.getProperty("udid");

        if (udid == null || udid.isEmpty()) {
            return config.getProperty("UDID");
        } else {
            return udid;
        }
    }

    public static String getTimeout() {
        String to = System.getProperty("timeout");

        if (to == null || to.isEmpty()) {
            return config.getProperty("timeout");
        }
        else{
            return to;
        }
    }

    public static String getSleep() {
        String s = System.getProperty("sleep");

        if (s == null || s.isEmpty()) {
            return config.getProperty("sleep");
        }
        else{
            return s;
        }
    }

    public static String getPortal(){

        String p = System.getProperty("mportal");
        if (p == null || p.isEmpty()){
            return config.getProperty("mportal");
        }
        else{return p;}
    }

    public static String getPlatform(){

        String pl = System.getProperty("platform");

        if (pl == null || pl.isEmpty()){
            return config.getProperty("platform");
        }
        else{
            return pl;
        }
    }

    public static String getOSVersion(){

        String os = System.getProperty("osVersion");
        if (os == null || os.isEmpty()){
            return config.getProperty("osVersion");
        }
        else{return os;}
    }

    public static String getJiraUri(){

        String jiraUser = System.getProperty("jiraUri");
        if (jiraUser == null || jiraUser.isEmpty()){
            return config.getProperty("jiraUri");
        }
        else{return jiraUser;}
    }

    public static String getJiraProject(){

        String jp = System.getProperty("jiraProject");
        if (jp == null || jp.isEmpty()){
            return config.getProperty("jiraProject");
        }
        else{return jp;}
    }

    public static String getJiraUser(){

        String ju = System.getProperty("jiraUser");
        if (ju == null || ju.isEmpty()){
            return config.getProperty("jiraUser");
        }
        else{return ju;}
    }

    public static String getJiraPassword(){

        String jiraPass = System.getProperty("jiraPass");
        if (jiraPass == null || jiraPass.isEmpty()){
            return config.getProperty("jiraPass");
        }
        else{
            return jiraPass;
        }
    }

    public static String getEpicLink(){
        String epicLink = System.getProperty("epicLink");
        if (epicLink == null || epicLink.isEmpty()){
            return config.getProperty("epicLink");
        }
        else{
            return epicLink;
        }
    }

    public static String getEnvironment(){

        String env = System.getProperty("environment");
        if (env == null || env.isEmpty()){
            return config.getProperty("environment");
        }
        else{
            return env;
        }
    }

    public static String getUserID(){
        String ui = System.getProperty("USER_ID");
        if (ui == null || ui.isEmpty()){
            return config.getProperty("USER_ID");
        }
        else{return ui;}
    }

    public static String getTimestamp(){

        //Current date in integer format for screenshot and html unique name

        String str = null;
        try {
            DateFormat dateFormat = new SimpleDateFormat("HH:mm:ss:SSS");
            Date date = new Date();
            str = dateFormat.format(date);
            str = str.replace(" ", "").replaceAll("/", "");
        }catch(Exception ignored){ }

        return str;
    }

    public static String getCountry(){
        String country = System.getProperty("country");

        if (country == null || country.isEmpty()) {
            return config.getProperty("country").substring(0,2);
        }
        else{
            return country.substring(0,2);
        }
    }

    public static String getTester(){

        String tester = System.getProperty("tester");
        if (tester == null || tester.isEmpty()){
            return config.getProperty("tester");
        }
        else{return tester;}
    }

    public static String getVersion(){

        String ver = System.getProperty("appVersion");
        if (ver == null || ver.isEmpty()){
            return config.getProperty("appVersion");
        }
        else{
            return ver;
        }
    }

    public static String getServiceId(){
        return config.getProperty("serviceId");
    }

    public static String getMTokenServiceId(){
        return config.getProperty("mTokenServiceId");
    }

    public static String getSMAP(){
        return config.getProperty("smap");
    }

    public static void getLog(){
        Reporter.log("<Thread-id: " + Thread.currentThread().getId() + ">", true);
    }

    static {
        String propertiesDir = System.getProperty("user.dir").replace("mobileTesting","");
        System.out.println("loading config.properties..");
        config = new Properties();
        File f1 = new File(propertiesDir+"config.properties");
        try {
            FileInputStream file = new FileInputStream(f1);
            config.load(file);
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("Implicit wait is : " + getImplicitWait());
        System.out.println("Wait is : " + getWait());
        System.out.println("Sleep time is : " + getSleep());
        System.out.println("Timeout is : " + getTimeout());
        System.out.println("Platform is : " + getPlatform() + " " + getOSVersion());
        System.out.println("Mobile is : " + getUDID());
        System.out.println("App version is : " + getVersion());
        System.out.println("User ID is : " + getUserID());

    }
}