import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.List;
import java.awt.*;
import java.io.FileWriter;

public class CriaArq {
    Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .create();
    public void salvaJson(List<End> lista) throws Exception {

    try{
        FileWriter fw = new FileWriter("arquivo.json");
        fw.write(gson.toJson(lista));
        fw.close();
    }catch(Exception ex){
        throw new Exception("Não consegui salvar no BD");
    }

    }


}
