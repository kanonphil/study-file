package com.green.security.controller;

//은행이 만든 클래스
public class Account {
  String owner;
  int money;

  public void updateMoney(int money){
    this.money = this.money + money;
  }

}
