protected void doGet(HttpServletRequest req, HttpServletResponse res)
        throws ServletException, IOException {

    HttpSession session = req.getSession(false);
    if (session == null) {
        res.sendRedirect("login.jsp");
        return;
    }

    ProductDAO dao = new ProductDAO();
    List<product> list = dao.getAllProducts();

    req.setAttribute("products", list);
    RequestDispatcher rd = req.getRequestDispatcher("products.jsp");
    rd.forward(req, res);
}
