package MiBanco;

import java.io.*;
import java.util.*;

public class ArchivoDB {

    public static void guardar(List<Cuenta> cuentas) {
        try (FileWriter fw = new FileWriter("MiBanco.db")) {
            for (Cuenta c : cuentas) {
                fw.write(c.getNumeroCuenta() + "," + c.getNombre() + "," + c.getSaldo() + "\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<Cuenta> cargar() {
        List<Cuenta> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("MiBanco.db"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] d = linea.split(",");
                lista.add(new Cuenta(d[0], d[1], Double.parseDouble(d[2])));
            }
        } catch (Exception e) {}

        return lista;
    }
}