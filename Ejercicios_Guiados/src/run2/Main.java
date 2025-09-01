package run2;

import models.Estudiante;

public class Main {

   public static void main(String[] args)
   {
       Estudiante estudiante1 = new Estudiante("Farid","23021073", 68.0F);
       Estudiante estudiante2 = new Estudiante("Dannya", "34022007", 96.8F);

       estudiante1.mostrainfo();
       estudiante1.verificar();
       estudiante2.mostrainfo();
       estudiante2.verificar();
   }

}
