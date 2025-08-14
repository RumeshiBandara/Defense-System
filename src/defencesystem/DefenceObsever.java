/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package defencesystem;


public interface DefenceObsever {
    void setMessage(String message);
    
    /**
     *
     * @param ischeck
     */
    void setAreaClear(boolean ischeck);
    
    void buttonController(int value);
    
  
}
