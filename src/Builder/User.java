package Builder;

//класс для которого реализуется билдер
public class User {
    //заприваченные неизменяемые параметры
    private final String firstName;
    private final String lastName;
    private final int age;
    private final String address;
    private final String email;
    private final String phone;

    //приватный конструктор принимающий билдер как параметр
    private User(UserBuilder builder) {
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.age = builder.age;
        this.address = builder.address;
        this.email = builder.email;
        this.phone = builder.phone;
    }

    //гетеры
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public String getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public String toString() {
        return "пользователь " + firstName + " " + lastName + "\nвозраст " + age + "\nадресс " + address + "\nemail " +
                email + "\nтелефон " + phone;
    }

    //внутренний статический(чтобы не создавать лишний объект) класс сборщика
    public static class UserBuilder {

        //обяхательные поля делаем final
        private final String firstName;
        private final String lastName;
        // остальным назначаем значение по умолчанию
        private int age = 0;
        private String address = "";
        private String email = "";
        private String phone = "";

        //конструктор с обязательными полями
        public UserBuilder(String firstName, String lastName) {
            this.firstName = firstName;
            this.lastName = lastName;
        }

        //методы для задания опциональных параметров
        public UserBuilder age(int age) {
            this.age = age;
            return this;
        }

        public UserBuilder email(String email) {
            this.email = email;
            return this;
        }

        public UserBuilder address(String address) {
            this.address = address;
            return this;
        }

        public UserBuilder phone(String phone) {
            this.phone = phone;
            return this;
        }

        //сам метод возвращающий пользователя
        public User build() {
            if (age < 0) {
                throw new IllegalArgumentException("incorrect age");
            } else {
                return new User(this);
            }
        }

    }

    public static void main(String[] args) {
        //пример использования
        User newUser = new User.UserBuilder("Pasha", "Greychka")
                .address("best counry in the world")
                .age(33)
                .email("Tshar@gimBrows.com")
                .build();
        System.out.println(newUser);
    }
}
