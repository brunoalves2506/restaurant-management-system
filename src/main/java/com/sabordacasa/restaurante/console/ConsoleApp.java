package com.sabordacasa.restaurante.console;

import com.sabordacasa.restaurante.model.*;

import java.math.BigDecimal;
import java.time.DayOfWeek;

public class ConsoleApp {

    public static void main(String[] args){

        //Proprietário
        Owner owner1 = new Owner(1, "Seu Antônio");

        // Caixa
        Cashier cashier1 = new Cashier(1, "Adriana");

        //Maitre
        Host host1 = new Host(1, "Gabriel");
        Host host2 = new Host(2, "Matheus");
        Host host3 = new Host(3, "Lucas");
        //-------------------------------------------

        //Garçom
        Waiter waiter1 = new Waiter(1, "Bruno");
        Waiter waiter2 = new Waiter(2, "Rafael");
        Waiter waiter3 = new Waiter(3, "douglas");
        //-------------------------------------------

        //Mesas
        Table table1 = new Table(1, 1, 4, Table.Area.SALON);
        Table table2 = new Table(2, 2, 4, Table.Area.BALCONY);
        Table table3 = new Table(3, 3, 4, Table.Area.SALON);
        Table table4 = new Table(4, 4, 4, Table.Area.SALON);
        Table table5 = new Table(5, 5, 4, Table.Area.SALON);
        Table table6 = new Table(6, 6, 4, Table.Area.SALON);
        Table table7 = new Table(7, 7, 4, Table.Area.SALON);
        Table table8 = new Table(8, 8, 4, Table.Area.SALON);
        Table table9 = new Table(9, 9, 4, Table.Area.SALON);
        Table table10 = new Table(10, 10, 4, Table.Area.SALON);
        //-------------------------------------------

        //Pratos
        MenuItem macarrao = new MenuItem(
            1,
            "macarrao",
             new BigDecimal("30.00"),
             MenuItem.Category.MAIN_COURSE,
            null);

        MenuItem parmegiana = new MenuItem(
                2,
                "Filé à parmegiana",
                new BigDecimal("49.00"),
                MenuItem.Category.MAIN_COURSE,
                null);

        MenuItem bife = new MenuItem(
                3,
                "Bife acebolado",
                new BigDecimal("42.00"),
                MenuItem.Category.MAIN_COURSE,
                null);

        MenuItem frango = new MenuItem(
                4,
                "Frango grelhado",
                new BigDecimal("38.00"),
                MenuItem.Category.MAIN_COURSE,
                null);

        MenuItem peixe = new MenuItem(
                5,
                "Peixe frito (tilápia)",
                new BigDecimal("46.00"),
                MenuItem.Category.MAIN_COURSE,
                null);

        MenuItem feijoada = new MenuItem(
                6,
                "Feijoada",
                new BigDecimal("52.00"),
                MenuItem.Category.MAIN_COURSE,
                DayOfWeek.SATURDAY);

        MenuItem dishOfTheDay = new MenuItem(
                7,
                "Prato do dia",
                new BigDecimal("29.00"),
                MenuItem.Category.MAIN_COURSE,
                null);
        //-------------------------------------------

        host1.allocateClients(table1);

        Service service1 = new Service(1, waiter1, table1);
        Order order1 = new Order(1, waiter1);
        service1.addOrder(order1);

        OrderItem orderItem1 = new OrderItem(1, peixe, 2, "", OrderItem.SideDish.FRENCH_FRIES);
        OrderItem orderItem2 = new OrderItem(2, parmegiana, 1, "", OrderItem.SideDish.SALAD);
        OrderItem orderItem3 = new OrderItem(3, dishOfTheDay, 2, "", OrderItem.SideDish.SALAD);
        OrderItem orderItem4 = new OrderItem(4, frango, 1, "", OrderItem.SideDish.SALAD);
        order1.addItem(orderItem1);
        order1.addItem(orderItem2);
        order1.addItem(orderItem3);
        order1.addItem(orderItem4);

        service1.requestClosure();

        Payment payment1 = new Payment(1, cashier1, service1, Payment.PaymentMethod.DEBIT_CARD);

        cashier1.receivePayment(cashier1, payment1, BigDecimal.valueOf(260.7));

        System.out.println(payment1);

    }

}
