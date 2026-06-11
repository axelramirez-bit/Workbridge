package Controller;

import Model.Usuario;
import Service.AuthService;
import View.Dashboard.DashboardAdmin;
import View.Dashboard.DashboardReclutador;
import View.Dashboard.DashboardTrabajador;
import View.Login.LoginFrame;
import javax.swing.JOptionPane;

public class LoginController {

    private LoginFrame view;
    private AuthService authService;

    public LoginController(
            LoginFrame view
    ) {

        this.view = view;
        authService
                = new AuthService();
    }

    public void iniciarSesion() {

        try {

            String correo
                    = view.getCorreo();

            String password
                    = view.getPassword();

            Usuario usuario
                    = authService.login(
                            correo,
                            password
                    );

            JOptionPane.showMessageDialog(
                    view,
                    "Bienvenido "
                    + usuario.getNombre()
            );

            abrirDashboard(usuario);

            view.dispose();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    view,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void abrirDashboard(
            Usuario usuario
    ) {

        switch (
                usuario.getRol()
        ) {

            case "trabajador":

                new DashboardTrabajador()
                        .setVisible(true);

                break;

            case "reclutador":

                new DashboardReclutador()
                        .setVisible(true);

                break;

            case "admin":

                new DashboardAdmin()
                        .setVisible(true);

                break;
        }
    }
}