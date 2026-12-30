package com.minibank.mini_bank;

public class CreateAccountRequest {
    private String ownerName;

    public CreateAccountRequest(String ownerName) {
        this.ownerName = ownerName;
    }
  public void setOwnerName(String ownerName){
        this.ownerName=ownerName;
  }
    public String getOwnerName() {
        return ownerName;
    }
}
