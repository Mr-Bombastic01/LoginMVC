package android.joaoa.loginmvc.view;

import android.joaoa.loginmvc.controller.UsuarioController;
import android.joaoa.loginmvc.model.Usuario;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText email, senha;
    private Button entrar, criar;
    Usuario usuario;
    UsuarioController controller;
}
