package mate.academy.bookingapp.util;

import java.math.BigDecimal;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import mate.academy.bookingapp.dto.accommodation.AccommodationResponseDto;
import mate.academy.bookingapp.dto.accommodation.CreateAccommodationRequestDto;
import mate.academy.bookingapp.dto.address.AddressResponseDto;
import mate.academy.bookingapp.dto.address.CreateAddressRequestDto;
import mate.academy.bookingapp.dto.booking.BookingResponseDto;
import mate.academy.bookingapp.dto.booking.CreateBookingRequestDto;
import mate.academy.bookingapp.dto.payment.CreatePaymentRequestDto;
import mate.academy.bookingapp.dto.payment.PaymentResponseDto;
import mate.academy.bookingapp.dto.user.UserRegistrationRequestDto;
import mate.academy.bookingapp.dto.user.UserResponseDto;
import mate.academy.bookingapp.model.Accommodation;
import mate.academy.bookingapp.model.AccommodationType;
import mate.academy.bookingapp.model.Address;
import mate.academy.bookingapp.model.Booking;
import mate.academy.bookingapp.model.BookingStatus;
import mate.academy.bookingapp.model.Payment;
import mate.academy.bookingapp.model.PaymentStatus;
import mate.academy.bookingapp.model.User;

public class TestUtil {

    public static final String DEFAULT_HOTEL_NAME = "New Hotel";
    public static final String UPDATED_HOTEL_NAME = "Updated Hotel";
    public static final String DEFAULT_SIZE = "225";
    public static final String UPDATED_SIZE = "500";
    public static final List<String> DEFAULT_AMENITIES = List.of("WiFi", "Breakfast", "Pool");
    public static final BigDecimal DEFAULT_DAILY_RATE = new BigDecimal("100.00");
    public static final BigDecimal UPDATED_DAILY_RATE = new BigDecimal("200.00");
    public static final int DEFAULT_AVAILABILITY = 1;

    public static final String STREET = "Serednefontanskaya 12";
    public static final String CITY = "Odesa";
    public static final String STATE = "Odesa";
    public static final String COUNTRY = "Ukraine";
    public static final String POSTAL_CODE = "65039";
    public static final BigDecimal LATITUDE = new BigDecimal("90.0");
    public static final BigDecimal LONGITUDE = new BigDecimal("-90.0");

    public static final Long DEFAULT_ACCOMMODATION_ID = 1L;
    public static final Long DEFAULT_BOOKING_ID = 1L;
    public static final Long DEFAULT_USER_ID = 1L;
    public static final Long NON_EXISTING_ID = 9999L;
    public static final Long DEFAULT_PAYMENT_ID = 1L;

    public static final String USER_EMAIL = "alex@example.com";
    public static final String USER_PASSWORD = "StrongPass123!";
    public static final String USER_FIRST_NAME = "Alex";
    public static final String USER_LAST_NAME = "Smith";
    public static final String USER_SHIPPING_ADDRESS = "123 Test Street";

    public CreateAccommodationRequestDto getCreateAccommodationRequestDto() {
        CreateAccommodationRequestDto dto = new CreateAccommodationRequestDto();
        dto.setName(DEFAULT_HOTEL_NAME);
        dto.setType(AccommodationType.HOUSE);
        dto.setLocation(getCreateAddressRequestDto());
        dto.setSize(DEFAULT_SIZE);
        dto.setAmenities(DEFAULT_AMENITIES);
        dto.setDailyRate(DEFAULT_DAILY_RATE);
        dto.setAvailability(DEFAULT_AVAILABILITY);
        return dto;
    }

    public CreateAccommodationRequestDto getUpdatedAccommodationRequestDto() {
        CreateAccommodationRequestDto dto = new CreateAccommodationRequestDto();
        dto.setName(UPDATED_HOTEL_NAME);
        dto.setType(AccommodationType.HOUSE);
        dto.setLocation(getCreateAddressRequestDto());
        dto.setSize(UPDATED_SIZE);
        dto.setAmenities(DEFAULT_AMENITIES);
        dto.setDailyRate(UPDATED_DAILY_RATE);
        dto.setAvailability(DEFAULT_AVAILABILITY);
        return dto;
    }

    public CreateAddressRequestDto getCreateAddressRequestDto() {
        CreateAddressRequestDto address = new CreateAddressRequestDto();
        address.setStreet(STREET);
        address.setCity(CITY);
        address.setState(STATE);
        address.setCountry(COUNTRY);
        address.setPostalCode(POSTAL_CODE);
        address.setLatitude(LATITUDE);
        address.setLongitude(LONGITUDE);
        return address;
    }

    public CreateBookingRequestDto getCreateBookingRequestDto() {
        CreateBookingRequestDto dto = new CreateBookingRequestDto();
        dto.setAccommodationId(DEFAULT_ACCOMMODATION_ID);
        dto.setCheckInDate(LocalDate.now().plusDays(3));
        dto.setCheckOutDate(LocalDate.now().plusDays(7));
        return dto;
    }

    public Booking getBooking() {
        Booking booking = new Booking();
        booking.setId(DEFAULT_BOOKING_ID);
        booking.setStatus(BookingStatus.PENDING);
        booking.setCheckInDate(LocalDate.now().plusDays(3));
        booking.setCheckOutDate(LocalDate.now().plusDays(7));
        booking.setUser(getUser());
        booking.setAccommodation(getAccommodation());
        return booking;
    }

    public BookingResponseDto getBookingResponseDto() {
        BookingResponseDto dto = new BookingResponseDto();
        dto.setBookingId(DEFAULT_BOOKING_ID);
        dto.setAccommodationName(DEFAULT_HOTEL_NAME);
        dto.setCheckInDate(LocalDate.now().plusDays(3));
        dto.setCheckOutDate(LocalDate.now().plusDays(7));
        dto.setAccommodationType(AccommodationType.HOUSE.name());
        dto.setLocation(getAddressResponseDto());
        dto.setSize(DEFAULT_SIZE);
        dto.setDailyRate(DEFAULT_DAILY_RATE);
        dto.setStatus(BookingStatus.PENDING);
        dto.setBookedBy(USER_FIRST_NAME + " " + USER_LAST_NAME);
        return dto;
    }

    public CreatePaymentRequestDto getCreatePaymentRequestDto() {
        CreatePaymentRequestDto dto = new CreatePaymentRequestDto();
        dto.setBookingId(DEFAULT_BOOKING_ID);
        dto.setUserId(DEFAULT_USER_ID);
        return dto;
    }

    public Payment getPayment() {
        Payment payment = new Payment();
        payment.setId(DEFAULT_BOOKING_ID);
        payment.setStatus(PaymentStatus.PENDING);
        payment.setBooking(getBooking());
        return payment;
    }

    public PaymentResponseDto getPaymentResponseDto() {
        PaymentResponseDto dto = new PaymentResponseDto();
        dto.setId(DEFAULT_BOOKING_ID);
        dto.setStatus(PaymentStatus.PENDING);
        dto.setBookingId(DEFAULT_BOOKING_ID);
        dto.setAmountToPay(DEFAULT_DAILY_RATE);
        dto.setSessionId("session_123");
        try {
            dto.setSessionUrl(new URL("https://session.url"));
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
        return dto;
    }

    public User getUser() {
        User user = new User();
        user.setId(DEFAULT_USER_ID);
        user.setEmail(USER_EMAIL);
        user.setFirstName(USER_FIRST_NAME);
        user.setLastName(USER_LAST_NAME);
        user.setPassword(USER_PASSWORD);
        user.setEnabled(true);
        return user;
    }

    public UserResponseDto getUserResponseDto() {
        UserResponseDto dto = new UserResponseDto();
        dto.setId(DEFAULT_USER_ID);
        dto.setEmail(USER_EMAIL);
        dto.setFirstName(USER_FIRST_NAME);
        dto.setLastName(USER_LAST_NAME);
        dto.setShippingAddress(USER_SHIPPING_ADDRESS);
        return dto;
    }

    public UserRegistrationRequestDto getSampleUserRegistrationRequest() {
        UserRegistrationRequestDto dto = new UserRegistrationRequestDto();
        dto.setEmail(USER_EMAIL);
        dto.setPassword(USER_PASSWORD);
        dto.setRepeatPassword(USER_PASSWORD);
        dto.setFirstName(USER_FIRST_NAME);
        dto.setLastName(USER_LAST_NAME);
        dto.setShippingAddress(USER_SHIPPING_ADDRESS);
        return dto;
    }

    public Accommodation getAccommodation() {
        Accommodation accommodation = new Accommodation();
        accommodation.setId(DEFAULT_ACCOMMODATION_ID);
        accommodation.setName(DEFAULT_HOTEL_NAME);
        accommodation.setType(AccommodationType.HOUSE);
        accommodation.setSize(DEFAULT_SIZE);
        accommodation.setDailyRate(DEFAULT_DAILY_RATE);
        accommodation.setAvailability(DEFAULT_AVAILABILITY);
        accommodation.setLocation(getAddress());
        accommodation.setAmenities(DEFAULT_AMENITIES);
        return accommodation;
    }

    public Address getAddress() {
        Address address = new Address();
        address.setStreet(STREET);
        address.setCity(CITY);
        address.setState(STATE);
        address.setCountry(COUNTRY);
        address.setPostalCode(POSTAL_CODE);
        address.setLatitude(LATITUDE);
        address.setLongitude(LONGITUDE);
        return address;
    }

    public AddressResponseDto getAddressResponseDto() {
        AddressResponseDto addressDto = new AddressResponseDto();
        addressDto.setId(DEFAULT_ACCOMMODATION_ID);
        addressDto.setStreet(STREET);
        addressDto.setCity(CITY);
        addressDto.setState(STATE);
        addressDto.setCountry(COUNTRY);
        addressDto.setPostalCode(POSTAL_CODE);
        addressDto.setLatitude(LATITUDE);
        addressDto.setLongitude(LONGITUDE);
        return addressDto;
    }

    public AccommodationResponseDto getSampleAccommodationResponseDto() {
        AccommodationResponseDto dto = new AccommodationResponseDto();
        dto.setId(DEFAULT_ACCOMMODATION_ID);
        dto.setName(DEFAULT_HOTEL_NAME);
        dto.setType(AccommodationType.HOUSE);
        dto.setLocation(getAddressResponseDto());
        dto.setSize(DEFAULT_SIZE);
        dto.setAmenities(DEFAULT_AMENITIES);
        dto.setDailyRate(DEFAULT_DAILY_RATE);
        dto.setAvailability(DEFAULT_AVAILABILITY);
        return dto;
    }

    public PaymentResponseDto getSamplePaymentResponseDto() {
        PaymentResponseDto dto = new PaymentResponseDto();
        dto.setId(DEFAULT_PAYMENT_ID);
        dto.setBookingId(DEFAULT_BOOKING_ID);
        dto.setStatus(PaymentStatus.PENDING);
        dto.setAmountToPay(DEFAULT_DAILY_RATE); // or any BigDecimal value
        dto.setSessionId("test-session-id");
        try {
            dto.setSessionUrl(new URL("http://localhost/session"));
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        return dto;
    }

    public Accommodation getUpdatedAccommodation() {
        Accommodation accommodation = new Accommodation();
        accommodation.setId(DEFAULT_ACCOMMODATION_ID);
        accommodation.setName(UPDATED_HOTEL_NAME);
        accommodation.setType(AccommodationType.HOUSE);
        accommodation.setSize(UPDATED_SIZE);
        accommodation.setDailyRate(UPDATED_DAILY_RATE);
        accommodation.setAvailability(DEFAULT_AVAILABILITY);
        accommodation.setLocation(getAddress());
        accommodation.setAmenities(DEFAULT_AMENITIES);
        return accommodation;
    }
}


