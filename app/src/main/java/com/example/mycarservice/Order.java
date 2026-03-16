package com.example.mycarservice;

public class Order {
    private String clientName;
    private String carModel;
    private String description;
    private String status;
    private double price;
    private String problemDetails;
    private String orderDate;
    private String appointmentDate;
    private String selectedService;
    private String selectedParts;
    private boolean isClientOrder;

    // Конструктор для механиков
    public Order(String clientName, String carModel, String description) {
        this.clientName = clientName;
        this.carModel = carModel;
        this.description = description;
        this.status = "В работе";
        this.price = 0.0;
        this.problemDetails = "Детали проблемы не указаны";
        this.isClientOrder = false;
    }

    // Конструктор для клиентов
    public Order(String clientName, String carModel, String selectedService,
                 String selectedParts, double price, String appointmentDate) {
        this.clientName = clientName;
        this.carModel = carModel;
        this.selectedService = selectedService;
        this.selectedParts = selectedParts;
        this.price = price;
        this.appointmentDate = appointmentDate;
        this.status = "Ожидает запчастей";
        this.description = "Заказ от клиента: " + selectedService;
        this.isClientOrder = true;
        this.orderDate = java.text.SimpleDateFormat.getDateInstance().format(new java.util.Date());
    }

    // Геттеры
    public String getClientName() { return clientName; }
    public String getCarModel() { return carModel; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public double getPrice() { return price; }
    public String getProblemDetails() { return problemDetails; }
    public String getOrderDate() { return orderDate; }
    public String getAppointmentDate() { return appointmentDate; }
    public String getSelectedService() { return selectedService; }
    public String getSelectedParts() { return selectedParts; }
    public boolean isClientOrder() { return isClientOrder; }

    // Сеттеры
    public void setStatus(String status) { this.status = status; }
    public void setPrice(double price) { this.price = price; }
    public void setProblemDetails(String problemDetails) { this.problemDetails = problemDetails; }
    public void setOrderDate(String orderDate) { this.orderDate = orderDate; }
    public void setAppointmentDate(String appointmentDate) { this.appointmentDate = appointmentDate; }
    public void setSelectedService(String selectedService) { this.selectedService = selectedService; }
    public void setSelectedParts(String selectedParts) { this.selectedParts = selectedParts; }
    public void setClientOrder(boolean clientOrder) { isClientOrder = clientOrder; }

    @Override
    public String toString() {
        return "Заказ: " + clientName + " - " + carModel;
    }
}