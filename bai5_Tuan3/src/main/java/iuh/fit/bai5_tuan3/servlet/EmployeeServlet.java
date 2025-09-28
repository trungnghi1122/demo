package iuh.fit.bai5_tuan3.servlet;

import iuh.fit.bai5_tuan3.dao.DepartmentDAO;
import iuh.fit.bai5_tuan3.dao.EmployeeDAO;
import iuh.fit.bai5_tuan3.model.Employee;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/employees")
public class EmployeeServlet extends HttpServlet {
    private EmployeeDAO employeeDAO;
    private DepartmentDAO departmentDAO;

    @Override public void init() {
        employeeDAO = new EmployeeDAO();
        departmentDAO = new DepartmentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            int deptId = Integer.parseInt(req.getParameter("deptId"));
            switch (action) {
                case "new" -> {
                    req.setAttribute("departments", departmentDAO.listAll());
                    req.setAttribute("employee", new Employee(0, "", 0, deptId));
                    req.getRequestDispatcher("/employee-form.jsp").forward(req, resp);
                }
                case "edit" -> {
                    int id = Integer.parseInt(req.getParameter("id"));
                    req.setAttribute("departments", departmentDAO.listAll());
                    req.setAttribute("employee", employeeDAO.findById(id));
                    req.getRequestDispatcher("/employee-form.jsp").forward(req, resp);
                }
                case "delete" -> {
                    int id = Integer.parseInt(req.getParameter("id"));
                    employeeDAO.delete(id);
                    resp.sendRedirect(req.getContextPath() + "/employees?deptId=" + deptId);
                }
                default -> {
                    req.setAttribute("deptId", deptId);
                    req.setAttribute("employees", employeeDAO.listByDept(deptId));
                    req.getRequestDispatcher("/employee-list.jsp").forward(req, resp);
                }
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {
        req.setCharacterEncoding("UTF-8");

        String idStr = req.getParameter("id");
        String name = req.getParameter("name");
        double salary = Double.parseDouble(req.getParameter("salary"));
        int deptId = Integer.parseInt(req.getParameter("departmentId"));

        try {
            if (idStr == null || idStr.isBlank() || "0".equals(idStr)) {
                employeeDAO.insert(new Employee(0, name, salary, deptId));
            } else {
                employeeDAO.update(new Employee(Integer.parseInt(idStr), name, salary, deptId));
            }
            resp.sendRedirect(req.getContextPath() + "/employees?deptId=" + deptId);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
