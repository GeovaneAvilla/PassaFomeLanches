package passafomelanches;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArquivoUtils {
    private static final String FILE_NAME = "usuarios.txt";

    // Guarda um novo utilizador no ficheiro sem apagar os antigos
    public static void salvarUsuario(Usuario u) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(u.getId() + ";" + u.getLogin() + ";" + u.getSenha() + ";" + u.getPerfil());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Erro ao gravar: " + e.getMessage());
        }
    }

    // Lê o ficheiro e devolve a lista de utilizadores para a memória
    public static List<Usuario> carregarUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            Usuario admin = new Usuario(1, "gerente", "admin123", "Gerente");
            salvarUsuario(admin);
            lista.add(admin);
            return lista;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] p = linha.split(";");
                lista.add(new Usuario(Integer.parseInt(p[0]), p[1], p[2], p[3]));
            }
        } catch (Exception e) {
            System.out.println("Erro ao carregar: " + e.getMessage());
        }
        return lista;
    }
}