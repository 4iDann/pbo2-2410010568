/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.model;
  
/** Petugas yang berhasil login. Hash kata sandi sengaja tidak disimpan di object ini. */ 
public record Pengguna(int id, String username, String nama) { 
}