package Algs.HashMap;

import java.util.HashMap;
import java.util.Map;

public class BankApplication {
    static HashMap<String,Integer> clients_data = new HashMap<>();
    static HashMap<String,Integer> clients_operation_counter = new HashMap<>();
    static public void putInfoInto(String name,Integer transfer){
        clients_data.put(name, transfer);
    }

    static public void getInfoOut(String target_name){
        clients_data.get(target_name);
    }

    static public void getAllAccounts(){
        for (Integer value : clients_data.values()){
            System.out.println(value);
        }
    }

    static public void getAllCouples(){
        for(Map.Entry<String,Integer> couple : clients_data.entrySet()){
            String client_name = couple.getKey();
            Integer client_acc = couple.getValue();
            System.out.println("Пользователь: " + client_name + " Счет:" + client_acc);
        }
    }

    static public void getRichestClient(){
        Integer curr_max_value = 0;
        for (Integer value : clients_data.values()){
            if (value > curr_max_value){
                curr_max_value = value;
            }
        }
        System.out.println(curr_max_value);
    }

    static public void poorPeasantsCounter(){
        Integer curr_Peasant_count = 0;
        for (Integer value : clients_data.values()){
            if (value < 0){
                curr_Peasant_count++;
            }
        }
        System.out.println(curr_Peasant_count);
    }

    static public void operationEngine(String client_target, Integer desired_amount){
        clients_data.put(client_target,desired_amount); //мы заносим деньги или снимаем

        Integer current_client_counter = clients_operation_counter.get(client_target); //получаем текущее количество операций
        clients_operation_counter.put(client_target, current_client_counter++); //прибавляем
    }

    static public void findMostActive(){
        Integer max_activity = 0;
        for (Integer curr_client_activity : clients_operation_counter.values()){
            if (curr_client_activity > max_activity){
                max_activity = curr_client_activity;
            }
        }
        System.out.println(max_activity);
    }

    static public void findCertainClient(String target_client){
        if (clients_data.containsKey(target_client)){
            System.out.println(clients_data.get(target_client));
            System.out.println(clients_operation_counter.get(target_client));
        };
        System.out.println("Клиент не найден");
    }
}
