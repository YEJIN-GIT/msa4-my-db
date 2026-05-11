package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {
    //  has-a 관계 : 종속성을 낮추다.
    private MyConnection myConnection;

    public  EmployeeRepository() {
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
        try ( // try ()에서 resource 작업 1,2,3 중 오류시 알아서 close해준다.
            // 1. 커넥션 객체 획득 (DB 연결)
            Connection conn = this.myConnection.getConn();

            // 2. Statement 객체 획득 (Query 실행 준비)
            Statement stmt = conn.createStatement();

            // 3. ResultSet 객체 획득 (Query 실행)
            ResultSet result = stmt.executeQuery(sql);
        ) {
            while (result.next()) { // next()실행시 한 레코드 읽어 오는데, 레코드 있으면 true/ 없으면 false반환
                EmployeeDTO employee = new EmployeeDTO();
                employee.setEmpId(result.getLong("emp_id"));
                employee.setBirth(result.getString("birth"));
                employee.setName(result.getString("name"));
                employee.setGender(result.getString("gender"));
                employee.setHireAt(result.getString("hire_at"));
                employee.setFireAt(result.getString("fire_at"));
                employee.setSupId(result.getLong("sup_id"));
                employee.setCreatedAt(result.getString("created_at"));
                employee.setUpdatedAt(result.getString("updated_at"));
                employee.setDeletedAt(result.getString("deleted_at"));
                list.add(employee);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return list;
    }

    public List<EmployeeDTO> getEmployeesLimit(int limit) {
        List<EmployeeDTO> list = new ArrayList<>();

        String sql =
                  " SELECT "
                + "    * "
                + " FROM "
                + "    employees "
                + " LIMIT ? "
        ;

        try( // try()에는 resource 처리
            Connection conn = this.myConnection.getConn();
            PreparedStatement pstmt = conn.prepareStatement(sql);
        ) {
            pstmt.setInt(1, limit); // Prepared Statement Set (resource처리 아님)

            try(    // try()에는 resource 처리
                // ResultSet 객채 획득 (Query 실행)
                ResultSet result = pstmt.executeQuery();
            ) {
                while (result.next()) { // next()실행시 한 레코드 읽어 오는데, 레코드 있으면 true/ 없으면 false반환
                    EmployeeDTO employee = new EmployeeDTO();

                    employee.setEmpId(result.getLong("emp_id"));
                    employee.setBirth(result.getString("birth"));
                    employee.setName(result.getString("name"));
                    employee.setGender(result.getString("gender"));
                    employee.setHireAt(result.getString("hire_at"));
                    employee.setFireAt(result.getString("fire_at"));
                    employee.setSupId(result.getLong("sup_id"));
                    employee.setCreatedAt(result.getString("created_at"));
                    employee.setUpdatedAt(result.getString("updated_at"));
                    employee.setDeletedAt(result.getString("deleted_at"));
                    list.add(employee);
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return list;
    }
}
