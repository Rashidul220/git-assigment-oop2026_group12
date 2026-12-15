class Vehicles{
  String type,colour;
  int speed,number_tyres;
  boolean canfly,canswim;
  Vehicles(String t,String c,int s,int tyres){
    type=t;
    colour=c;
    speed=s;
    number_tyres=tyres;
    canfly=false;
    canswim=false;

  
  }
  Vehicles(String t,String c,int s,int tyres,boolean fly){
   type=t;
   colour=c;
   speed=s;
   number_tyres=tyres;
   canfly=fly;
   canswim=false;

  }
  Vehicles(String t,String c,int s,int tyres,boolean fly,boolean swim){
    type=t;
   colour=c;
   speed=s;
   number_tyres=tyres;
   canfly=fly;
   canswim=swim;

  }
  void accelerate() {
    speed = speed + 10;
    System.out.println(type + " is accelerating!");
}
  void details(){
   System.out.println("Type : "+type);
   System.out.println("Colour : "+colour);
   System.out.println("Speed : "+speed);
   System.out.println("Number_Tyres : "+number_tyres);
   System.out.println("CanFly : "+canfly);
   System.out.println("CanSwim : "+canswim);
   System.out.println("...............");
  }

}
public class VehiclesApp{
  public static void main(String []args){
    Vehicles motorbike=new Vehicles("Kawasaki","Black",250,2);
    Vehicles car=new Vehicles("Ford","Black",90,4);
    Vehicles truck=new Vehicles("Marcedes","Black",80,6);
    Vehicles aeroplane=new Vehicles("Airbus","White",1000,6,true);
    Vehicles boat=new Vehicles("Boat","white",50,0,false,true);
    Vehicles helicopter = new Vehicles("Heli423", "Black", 250, 0, true);
    Vehicles bus = new Vehicles("Volvo", "Blue", 80, 6);
Vehicles train = new Vehicles("Siemens", "White", 200, 16);
Vehicles bicycle = new Vehicles("Giant", "Red", 40, 2);
    motorbike.accelerate();
    motorbike.details();
    car.details();
    truck.details();
    aeroplane.details();
    boat.details();
    helicopter.details();
    bus.details();
train.details();
bicycle.details();
  }
}
