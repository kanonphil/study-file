package com.green.security.controller;

public class MyAccount extends Account{

  public void updateMoney(int money){
    this.money = this.money - money;
  }
}
