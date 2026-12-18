package filter;


import java.io.IOException;
import javax.inject.Inject;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import view.UsuarioLogadoView;

@WebFilter(urlPatterns = {"/*"})
public class AutenticacaoFilter implements Filter {

    @Inject
    private UsuarioLogadoView usuarioLogadoView;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        String contextPath = request.getContextPath();
        String uri = request.getRequestURI();

        boolean isLoginPage = uri.equals(contextPath + "/")
                || uri.equals(contextPath + "/login.xhtml");
        boolean isResource = uri.startsWith(contextPath + "/javax.faces.resource/");

        // Libera página de login e recursos CSS/JS do JSF/PrimeFaces
        if (isLoginPage || isResource) {
            chain.doFilter(req, res);
            return;
        }

        // Cabeçalhos sem cache para impedir que o botão "Voltar" do navegador exiba telas protegidas
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);

        boolean logado = (usuarioLogadoView != null && usuarioLogadoView.isLogado());

        if (!logado) {
            // Verifica se havia um cookie de sessão anterior que expirou por inatividade
            boolean sessaoExpirada = request.getRequestedSessionId() != null
                    && !request.isRequestedSessionIdValid();

            String destino = contextPath + "/login.xhtml"
                    + (sessaoExpirada ? "?expirado=true" : "");

            if (isAjaxRequest(request)) {
                // Resposta XML partial-response exigida pelo PrimeFaces/JSF em chamadas AJAX
                response.setContentType("text/xml;charset=UTF-8");
                response.getWriter().print(
                        "<?xml version=\"1.0\" encoding=\"UTF-8\"?>"
                        + "<partial-response><redirect url=\"" + destino + "\"></redirect></partial-response>"
                );
                response.flushBuffer();
            } else {
                response.sendRedirect(destino);
            }
            return;
        }

        chain.doFilter(req, res);
    }

    private boolean isAjaxRequest(HttpServletRequest request) {
        return "partial/ajax".equals(request.getHeader("Faces-Request"));
    }

    @Override
    public void destroy() {
    }
}