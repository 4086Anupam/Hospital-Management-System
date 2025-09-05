package hospital.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class conn {

    Connection connection;
    Statement statement;



    public conn(){
        //  Database Connection
        try {

          connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/HOSPITAL_MANAGEMENT_SYSTEM","root","anupam");
          statement =connection.createStatement();

        }catch(Exception e){
            e.printStackTrace();
        }

    }


}
