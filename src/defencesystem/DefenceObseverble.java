/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package defencesystem;

import java.util.ArrayList;


public class DefenceObseverble {
    private ArrayList<DefenceObsever>observerList=new ArrayList<>();
    
    public void addDefenceObsever(DefenceObsever defenceObsever){
        observerList.add(defenceObsever);
    }
    public void removeDefenceObsever(DefenceObsever defenceObsever){
        observerList.remove(defenceObsever);
    }
    public void sendMessage(String message){
        for(DefenceObsever obsever:observerList){
             obsever.setMessage(message);
        }
      
    }
    public void areaClear(boolean isCheck){
        for(DefenceObsever obsever:observerList){
          obsever.setAreaClear(isCheck);
        }
    }
    public void setButtonController(int value){
       for(DefenceObsever obsever:observerList){
          obsever.buttonController(value);
        }
    }
    public void sendPrivateMessage(String message,String observer){
        for(DefenceObsever obsever:observerList){
            if(obsever.toString().equalsIgnoreCase(observer) ){
                obsever.setMessage(message);
                break;
            }   
        }
        
    }
    
   
    
}
