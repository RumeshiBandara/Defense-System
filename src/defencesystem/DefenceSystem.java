/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package defencesystem;


public class DefenceSystem {
    public static void main(String[] args) {
        DefenceObseverble obsever = new DefenceObseverble();
        MainControllerWindow mainController=new  MainControllerWindow(obsever);
        
        obsever.addDefenceObsever(new HelicopterWindow(mainController));
        obsever.addDefenceObsever(new TankWindow(mainController));
        obsever.addDefenceObsever(new SubmarineWindow(mainController));
     
    }
    
}
