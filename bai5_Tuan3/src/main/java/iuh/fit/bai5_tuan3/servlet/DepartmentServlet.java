package iuh.fit.bai5_tuan3.servlet;

import iuh.fit.bai5_tuan3.dao.DepartmentDAO;
import iuh.fit.bai5_tuan3.model.Department;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/departments")
public class DepartmentServlet extends HttpServlet {
    private DepartmentDAO dao;

    @Override public void init() { dao = new DepartmentDAO(); }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new" -> {
                    req.setAttribute("department", new Department());
                    req.getRequestDispatcher("/department-form.jsp").forward(req, resp);
                }
                case "edit" -> {
                    int id = Integer.parseInt(req.getParameter("id"));
                    req.setAttribute("department", dao.findById(id));
                    req.getRequestDispatcher("/department-form.jsp").forward(req, resp);
                }
                case "delete" -> {
                    int id = Integer.parseInt(req.getParameter("id"));
                    dao.delete(id);
                    resp.sendRedirect(req.getContextPath() + "/departments");
                }
                case "search" -> {
                    String kw = req.getParameter("kw");
                    req.setAttribute("kw", kw);
                    req.setAttribute("departments", dao.searchByName(kw));
                    req.getRequestDispatcher("/department-list.jsp").forward(req, resp);
                }
                default -> {
                    req.setAttribute("departments", dao.listAll());
                    req.getRequestDispatcher("/department-list.jsp").forward(req, resp);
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

        try {
            if (idStr == null || idStr.isBlank() || "0".equals(idStr)) {
                dao.insert(new Department(0, name));
            } else {
                dao.update(new Department(Integer.parseInt(idStr), name));
            }
            resp.sendRedirect(req.getContextPath() + "/departments");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
