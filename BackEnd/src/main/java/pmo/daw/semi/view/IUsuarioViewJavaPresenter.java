package pmo.daw.semi.view;

import pmo.daw.semi.presenter.UsuarioPresenterJava;

public interface IUsuarioViewJavaPresenter {
	String getNombre();

	String getEmail();

	String getId();

	void mostrarUsuarios(String usuarios);

	void mostrarMensaje(String mensaje);

	void setPresenter(UsuarioPresenterJava presenter);
}
