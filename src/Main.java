
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        ConsultaCEP consulta = new ConsultaCEP();
        Scanner sc = new Scanner(System.in);


        List<End> listaDeEnd = new ArrayList<>();
        String cep = "";

        while(!cep.equalsIgnoreCase("sair")) {
                System.out.println("Digite um CEP para busca: ");
                cep =  sc.nextLine();

                if(cep.equalsIgnoreCase("sair")) {
                    break;
                }
            try {

                End novoEndereco = consulta.ConsultaEndereco(cep);
                listaDeEnd.add(novoEndereco);


            } catch (RuntimeException e) {
                System.out.println("Erro ao consultar CEP");
                System.out.println(e.getMessage());

            }

        }

        CriaArq esc = new CriaArq();
        esc.salvaJson(listaDeEnd);
    }

}