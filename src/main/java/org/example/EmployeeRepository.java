package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {
    private MyConnection myConnection;

    public EmployeeRepository() {
        this.myConnection = new MyConnection();
    }

    public List<EmployeeDTO> getEmployees(int limit) {
        List<EmployeeDTO> list = new ArrayList<>();

        String sql =
              " SELECT "
            + "    * "
            + " FROM "
            + "    employees "
            + " LIMIT 10 "
        ;

        try(
            //Connection 객체획득(DB연결)
            Connection conn = this.myConnection.getConn();

            //Statement 객체 획득 (Query 실행 준비)
            Statement pstmt = conn.createStatement();

            // ResultSet 객체획득 쿼리실행
             ResultSet result = pstmt.executeQuery(sql);
        ) {
            while(result.next()){
            EmployeeDTO employee = new EmployeeDTO();

            employee.setEmpId(result.getLong("emp_id"));
            employee.setBirth(result.getString("birth"));
            employee.setName(result.getString("name"));
            employee.setGender(result.getString("gender"));
            employee.setHireAt(result.getString("hire_at"));
            employee.setFireAt(result.getString("fire_at"));
            employee.setSupID(result.getLong("sup_id"));
            employee.setCreatedAt(result.getString("created_at"));
            employee.setUpdatedAt(result.getString("updated_at"));
            employee.setDeleteAt(result.getString("deleted_at"));
            list.add(employee);
            }

        } catch(Exception e) {
            System.out.println(e.getMessage());
            throw new RuntimeException(e);
        }

        return list;

    }

    public List<EmployeeDTO> getEmployeesLimit(int limit){
        List<EmployeeDTO> list = new ArrayList<>();

        String sql =
              " SELECT "
             + "    * "
             + " FROM "
             + "    employees "
             + " LIMIT ? "
        ;

        try(
          // Connection 객체획득(DB 연결)
           Connection conn = this.myConnection.getConn();

           //PreparedStatement 객체획득 (Query실행준비)
           PreparedStatement pstmt = conn.prepareStatement(sql);
        ) {
            pstmt.setInt(1, limit);

        try (
            //Resultset 객체획득(Query실행)
            ResultSet result = pstmt.executeQuery();
        ) {
           while (result.next()) {
               EmployeeDTO employee = new EmployeeDTO();

               employee.setBirth(result.getString("birth"));
               employee.setName(result.getString("name"));
               employee.setGender(result.getString("gender"));
               employee.setHireAt(result.getString("hire_at"));
               employee.setFireAt(result.getString("fire_at"));
               employee.setSupID(result.getLong("sup_id"));
               employee.setCreatedAt(result.getString("created_at"));
               employee.setUpdatedAt(result.getString("updated_at"));
               employee.setDeleteAt(result.getString("deleted_at"));
               list.add(employee);

            }
        } catch (Exception e) {
          throw new RuntimeException(e);
          }

        }catch(Exception e) {
            throw new RuntimeException(e);
        }
    return list;
    }
}

