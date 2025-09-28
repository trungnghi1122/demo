package iuh.fit.bai5_tuan3.util;

import javax.naming.InitialContext;
import javax.sql.DataSource;
import java.sql.Connection;

public class DBUtil {
    private static DataSource dataSource;
    static {
        try {
            InitialContext ctx = new InitialContext();
            dataSource = (DataSource) ctx.lookup("java:comp/env/jdbc/schemadb");
        } catch (Exception e) {
            throw new RuntimeException("JNDI lookup failed", e);
        }
    }
    public static Connection getConnection() throws Exception {
        return dataSource.getConnection();
    }
}
