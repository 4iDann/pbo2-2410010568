/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.dao; 
  
import id.ac.uniska.pbo2.siperpus.model.Pengguna; 
  
/** Kontrak akses data pengguna. Hanya punya satu method sehingga mudah diganti lambda di test. */ 
public interface PenggunaDao { 
  
    /** Mengembalikan pengguna jika username dan hash kata sandi cocok, atau null jika tidak. */ 
    Pengguna cariDenganHash(String username, String hashKataSandi); 
}