import java.util.*;
import java.io.*;
class vehicle
{
String M_name;
int M_num;
int year;
String Manufacturer ;
String country ;
}
class spare_parts
{
String Sp_name ;
int[] C_modles = new int[5];
int price;
int quality ;
int curr_stock;
}
class custumor
{
void det(vehicle V)
{
Scanner s = new Scanner(System.in);

System.out.println("Enter the detais of the car");
System.out.print("MOdel Name : ");
V.M_name = s.nextLine();
System.out.print("Model Number : ");
V.M_num = s.nextInt();

System.out.print("Year Of Manufacture : ");
V.year = s.nextInt();
System.out.print("Manufacturer : ");
s.nextLine();
V.Manufacturer = s.nextLine();
System.out.print("Country of Origin : ");
V.country = s.nextLine();
}

void update(spare_parts[] SP)
{
Random r = new Random();
for(int i=0;i<10;i++)
{
SP[i] = new spare_parts();
SP[i].Sp_name = "SP";
int k = r.nextInt(10)+1;
for(int j=0;j<5;j++)
{
SP[i].C_modles[j] = r.nextInt(10)+1;
}
SP[i].price = k*1000;
SP[i].quality = k%3;
SP[i].curr_stock=k*5;
}
}

void parts(spare_parts[] SP,vehicle V)
{
int cost = 0;
Scanner s = new Scanner(System.in);
for(int i=0;i<10;i++)
{
System.out.println( (i+1) + ". " + SP[i].Sp_name + " " +(i+1) + "  Current Stock : " + SP[i].curr_stock );
}
System.out.println("Choose the spare parts you want to replace");
System.out.println("(if you are completed enter '-1')");
int[] choise = new int[10];

int idx=0;
choise[idx] = 0;
while(choise[idx]!=-1)
{
choise[idx] = s.nextInt();
if( choise[idx] == -1)break;
else
{
boolean compatible=false;
int j = choise[idx];
for(int k=0;k<5;k++)
{
if(SP[j].C_modles[k] == V.M_num)
{
compatible = true;
break;
}
}
if(!compatible)
{
System.out.println("!!SELECTED PART IS NOT COMPATIBLE!!");
}
else idx++;
}
}
System.out.println("The parts Replaced : ");
for(int i=0;i<idx;i++)
{
int x = choise[i];
System.out.println("SP " + choise[i] + "  Price : " + SP[x].price  );
cost = cost + SP[x].price;
SP[x-1].curr_stock--;
}
System.out.println("TOTAL COST : "+cost);
System.out.println();
System.out.println();
}
void summ(spare_parts[] SP,vehicle V)
{
System.out.println("Vehicle Name : " +V.M_name );
System.out.println("Vehicle Model.no : " +V.M_num );
System.out.println("Vehicle Year Of Manufacture : " +V.year );
System.out.println("Vehicle Manufacturer : " +V.Manufacturer );
System.out.println("Vehicle Country : " +V.country );
System.out.println();
System.out.println();
System.out.println("-- UPDATED INVENTORY --" );
System.out.println();
for(int i=0;i<10;i++)
{
System.out.println( SP[i].Sp_name + " " +(i+1) + "  Current Stock : " + SP[i].curr_stock );
}
}
}
public class Q1
{
public static void main(String[] args)
{
Scanner s = new Scanner(System.in);
System.out.println("Welcome to AUDI Service centre");
custumor c = new custumor();
vehicle V = new vehicle();
c.det(V);
//System.out.println(V.M_name);
spare_parts[] SP = new spare_parts[10];
c.update(SP);
c.parts(SP,V);
c.summ(SP,V);
}
}
