package JDBC_1Pratica.Controle_estacionamento;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
public class Controle_estacionamento {
    private static final String URL = "jdbc:mysql://localhost:3306/Controle_estacionamento";
    private static final String USUARIO = "root";
    private static final String SENHA = "";
    public void registrarEntrada(String placa, String modelo, String cor, String vaga, String dataHoraEntrada) {
        String sql = "INSERT INTO registros_vagas (placa, modelo, cor, vaga_escolhida, data_hora_entrada) VALUES ('"
                + placa + "', '"
                + modelo + "', '"
                + cor + "', '"
                + vaga + "', '"
                + dataHoraEntrada + "')";

        try (Connection conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
             Statement stmt = conexao.createStatement()) {

            stmt.executeUpdate(sql);
            System.out.println("\nVeículo registrado! Vaga " + vaga + " ocupada com sucesso.");
        } catch (SQLException e) {
            System.err.println(" Erro ao registrar veículo: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Controle_estacionamento estacionamento = new Controle_estacionamento();


        try (Scanner teclado = new Scanner(System.in)) {

            System.out.println(" SISTEMA DE CONTROLE DE ESTACIONAMENTO");


            System.out.print("Digite a placa do veículo: ");
            String placa = teclado.nextLine();

            System.out.print("Digite o modelo do veículo (ex: Civic, Onix): ");
            String modelo = teclado.nextLine();

            System.out.print("Digite a cor do veículo: ");
            String cor = teclado.nextLine();


            String[] vagasDisponiveis = {"Vaga A-01", "Vaga A-02", "Vaga B-05", "Vaga B-06", "Vaga C-10"};

            System.out.println("\nSelecione uma das vagas disponíveis abaixo:");
            for (int i = 0; i < vagasDisponiveis.length; i++) {
                System.out.println("[" + (i + 1) + "] " + vagasDisponiveis[i]);
            }

            System.out.print("Digite o número da vaga desejada (1 a 5): ");
            int opcaoVaga = teclado.nextInt();


            if (opcaoVaga < 1 || opcaoVaga > 5) {
                System.out.println(" Opção de vaga inválida! Operação cancelada.");
                return;
            }

            String vagaEscolhida = vagasDisponiveis[opcaoVaga - 1];


            LocalDateTime agora = LocalDateTime.now();
            DateTimeFormatter formatador = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String dataHoraAtual = agora.format(formatador);


            estacionamento.registrarEntrada(placa, modelo, cor, vagaEscolhida, dataHoraAtual);
        }
    }
}
