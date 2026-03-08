import java.lang.reflect.Method;
import java.util.List;


public class Main {


    public static void main(String[] args) {
        try{

            //obtem a classe
            Class<?> classeLista = Class.forName("java.util.ArrayList");

            //obtem o objeto

            Object lista = classeLista.getDeclaredConstructor().newInstance();

            //pega o metodo add

            Method metodoAdd = classeLista.getMethod("add", Object.class);

            //adiciona elementos com reflection

            metodoAdd.invoke(lista, "Teste 1");
            metodoAdd.invoke(lista, "Teste 2");
            metodoAdd.invoke(lista, "Teste 3");
            metodoAdd.invoke(lista, "adicionei mais um por teste puro");

            //pega o metodo size

            Method metodoSize = classeLista.getMethod("size");

            int tamanho = (int) metodoSize.invoke(lista);

            //pega o metodo get

            Method metodoGet = classeLista.getMethod("get", int.class);

            //adicionar a lista com reflection

            for (int i = 0; i < tamanho; i++){
                Object valor = metodoGet.invoke(lista, i);
                System.out.println(valor);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
