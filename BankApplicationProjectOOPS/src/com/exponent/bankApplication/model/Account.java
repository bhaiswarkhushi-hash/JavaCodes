
package com.exponent.bankApplication.model;

/**
 * @author Khushi
 *
 */

public class Account {

    private long accountNumber;

    private String name;

    private String aadharcardNumber;

    private String pancard;

    private long contact;

    private String email;

    private double accountBalance;

    //Here Encapsulation pillar is used

    public long getAccountNumber() {

        return accountNumber;

    }

    public void setAccountNumber(long accountNumber) {

        this.accountNumber = accountNumber;

    }

    public String getName() {

        return name;

    }

    public void setName(String name) {

        this.name = name;

    }

    public String getAadharcardNumber() {

        return aadharcardNumber;

    }

    public void setAadharcardNumber(String aadharcardNumber) {

        this.aadharcardNumber = aadharcardNumber;

    }

    public String getPancard() {

        return pancard;

    }

    public void setPancard(String pancard) {

        this.pancard = pancard;

    }

    public long getContact() {

        return contact;

    }

    public void setContact(long contact) {

        this.contact = contact;

    }

    public String getEmail() {

        return email;

    }

    public void setEmail(String email) {

        this.email = email;

    }

    public double getAccountBalance() {

        return accountBalance;

    }

    public void setAccountBalance(double accountBalance) {

        this.accountBalance = accountBalance;

    }

    @Override
    public String toString() {

        return "Account [accountNumber=" + accountNumber + ", name=" + name + ", aadharcardNumber=" + aadharcardNumber
                + ", pancard=" + pancard + ", contact=" + contact + ", email=" + email + ", accountBalance="
                + accountBalance + "]";

    }

}
