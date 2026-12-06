package Java_196_hours_main_subject.AnonClassesAndENUMs;

public class SendCreator {
    public static NotificationSender CreateSender(MessageType type){
        switch (type) {
            case EMAIL:
                return new NotificationSender() {
                    @Override
                    public void send(String message) {
                        //Отсылаем сообщение попочте...
                    }
                };
            case SMS:
                return new NotificationSender() {
                    @Override
                    public void send(String message) {
                        //Отсылаем сообщение посмс...
                    }
                };
            case PUSH:
                return new NotificationSender() {
                    @Override
                    public void send(String message) {
                        //Пуш уведомление?
                    }
                };
            default:
                throw new IllegalArgumentException("Неизвестный тип сообщения: " + type);
        }
    }
}
