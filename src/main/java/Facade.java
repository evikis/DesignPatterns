public class Facade {
    public static void main(String[] args) {
        System.out.println("\n~Бронирование поездки~");

        TravelFacade facade = new TravelFacade();
        //все ок
        System.out.println("Поездка запланирована");
        facade.planTrip();
        //отмена по непредвиденным обстоятелствам
        System.out.println("Поездка отменена");
        facade.cancelTrip();
    }
}

class FlightBooking{
    public void book(){
        System.out.println("Рейс забронирован");
    }

    public void cancel(){
        System.out.println("Рейс отменен");
    }
}

class HotelBooking{
    public void book(){
        System.out.println("Номер забронирован");
    }

    public void cancel(){
        System.out.println("Бронь отменена");
    }
}

class CarRental{
    public void book(){
        System.out.println("Автомобиль арендован");
    }

    public void cancel(){
        System.out.println("Аренда автомобиля отменена");
    }
}

class TravelFacade{
    private final FlightBooking flight = new FlightBooking();
    private final HotelBooking hotel = new HotelBooking();
    private final CarRental car = new CarRental();

    public void planTrip(){
        flight.book();
        hotel.book();
        car.book();
        System.out.println("Поездка спланирована успешно!");
    }

    public void cancelTrip(){
        flight.cancel();
        hotel.cancel();
        car.cancel();
        System.out.println("Поездка отменена");
    }

    @Override
    public String toString() {
        return "TravelFacade{" +
                "flight=" + flight +
                ", hotel=" + hotel +
                ", car=" + car +
                '}';
    }
}









