package com.edtech.EdutechApp.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "widgets")
public class Widgets
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int widget_id;

    private String logo;
    private String icon;
    private String bg_color;
    private String icon_color;
    private String text_color;
    private String button_color;
    
    public Widgets()
    {

    }

    public Widgets(String logo, String icon, String bg_color, String icon_color, String text_color,
            String button_color) {
        this.logo = logo;
        this.icon = icon;
        this.bg_color = bg_color;
        this.icon_color = icon_color;
        this.text_color = text_color;
        this.button_color = button_color;
    }

    public int getWidget_id() {
        return widget_id;
    }

    public void setWidget_id(int widget_id) {
        this.widget_id = widget_id;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getBg_color() {
        return bg_color;
    }

    public void setBg_color(String bg_color) {
        this.bg_color = bg_color;
    }

    public String getIcon_color() {
        return icon_color;
    }

    public void setIcon_color(String icon_color) {
        this.icon_color = icon_color;
    }

    public String getText_color() {
        return text_color;
    }

    public void setText_color(String text_color) {
        this.text_color = text_color;
    }

    public String getButton_color() {
        return button_color;
    }

    public void setButton_color(String button_color) {
        this.button_color = button_color;
    }

    

    
}
