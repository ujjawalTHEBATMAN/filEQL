package Project.FilSQL;

import java.io.File;
import java.io.FileNotFoundException;
import java.nio.file.Path;
import java.util.Locale;

public class main {
    private String PATH;
    private boolean isDatabase=false;
    private String databaseName;
    public main(String Path){
        try{
            File temp=new File(Path);
            if(temp.exists()){
                throw new FileNotFoundException();
            }
            else if(temp.isFile()){
                throw new IllegalArgumentException("File Not Allowed ! ");
            }
            else{
                this.PATH=Path;
            }
        }
        catch(Exception e){
            this.PATH="/home/ujjawal";
        }
    }
    public void command(String command){
        String[] tokenCollector=command.split("\\s+");
        if(tokenCollector.length<=0){
            return;
        }

        switch(tokenCollector[0]){
            case "select":{

                break;
            }
            case "create":{
                if(tokenCollector.length>=3){
                    ProcessTokenizerforCreate(tokenCollector);
                }
                else{
                    // throw new IllegalArgumentException("create not meant to be less then length or teken <= 3 ");
                    System.out.println("create command not allowed ");
                }
                break;
            }
            case "alter":{

                break;
            }
            case "drop":{
                break;
            }
            case "rename":{
                break;
            }
            case "insert":{
                break;
            }
            case "update":{
                break;
            }
            case "delete":{

                break;
            }
            case "grant":{
                break;
            }
            case "revoke":{

                break;
            }
            case "rollback":{

                break;
            }
            case "commit":{

                break;
            }
            case "use":{

                break;
            }
            default:{
                break;
            }
        }

    }
    public void ProcessTokenizerforCreate(String[] s){
        // create database and table
        if(s[1].equalsIgnoreCase("Databases")){
            // databases creaton task
            if(!isDatabase){
                createDatabase(s[2]); // passing database name
            }
            else{
                System.out.println("we dont allowed to create database inside database");
            }
        }
        else if(s[1].equalsIgnoreCase("tables")){
            // tables create task
            if(isDatabase){
                // logic to create the table inside teh database ok

            }
            else {
                System.out.println("we dont alowwed to create table wihtout any database use ");
            }
        }
    }
    private void createDatabase(String databaseName){
        File fs=new File(PATH+"/"+databaseName);
        fs.mkdir();

    }
    public void ProcessTokenizerforUse(String[] s){
        // create database and table


    }


    public void cliRunner(){
        while(true){
            command(IO.readln("->").trim());
        }
    }

    static void main() {
        main a=new main("/ujjawal");
        a.cliRunner();
    }
}
