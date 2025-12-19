//package com.vetclinic.init;
//
//import com.vetclinic.entities.*;
//import com.vetclinic.repositories.*;
//import jakarta.annotation.PostConstruct;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Component;
//
//import java.time.LocalDate;
//import java.util.HashSet;
//import java.util.Set;
//
//@Component
//@RequiredArgsConstructor
//public class TestDataInitializer {
//
//    private final PetRepository petRepository;
//    private final MedicalHistoryRepository medicalHistoryRepository;
//    private final OwnerRepository ownerRepository;
//    private final SpecialistRepository specialistRepository;
//
//    @PostConstruct
//    public void init() {
//        // Очистка базы перед заполнением (для тестовых целей)
//        petRepository.deleteAll();
//        medicalHistoryRepository.deleteAll();
//        ownerRepository.deleteAll();
//        specialistRepository.deleteAll();
//
//        // Создание специалистов
//        Specialist drSmith = new Specialist(null, "Доктор Смит", "Терапевт");
//        Specialist drJohnson = new Specialist(null, "Доктор Джонсон", "Хирург");
//
//        specialistRepository.save(drSmith);
//        specialistRepository.save(drJohnson);
//
//        // Создание хозяев
//        Owner owner1 = new Owner(null, "Иван Иванов", "+79001234567");
//        Owner owner2 = new Owner(null, "Мария Петрова", "+79009876543");
//        Owner owner3 = new Owner(null, "Алексей Сидоров", "+79005556677");
//
//        ownerRepository.save(owner1);
//        ownerRepository.save(owner2);
//        ownerRepository.save(owner3);
//
//        // Создание питомцев
//        Pet catBarsik = new Pet(null, "Барсик", "Кошка", null, drSmith, new HashSet<>());
//        Pet dogRex = new Pet(null, "Рекс", "Собака", null, drJohnson, new HashSet<>());
//        Pet parrotKesha = new Pet(null, "Кеша", "Попугай", null, drSmith, new HashSet<>());
//
//        // Сохранение питомцев сначала без связей
//        catBarsik = petRepository.save(catBarsik);
//        dogRex = petRepository.save(dogRex);
//        parrotKesha = petRepository.save(parrotKesha);
//
//        // Создание историй болезней
//        MedicalHistory barsikHistory = new MedicalHistory(null, "Простуда", LocalDate.now().minusDays(5), catBarsik);
//        MedicalHistory rexHistory = new MedicalHistory(null, "Перелом лапы", LocalDate.now().minusDays(10), dogRex);
//        MedicalHistory keshaHistory = new MedicalHistory(null, "Проблемы с перьями", LocalDate.now().minusDays(3), parrotKesha);
//
//        medicalHistoryRepository.save(barsikHistory);
//        medicalHistoryRepository.save(rexHistory);
//        medicalHistoryRepository.save(keshaHistory);
//
//        // Обновление связей OneToOne (Pet ↔ MedicalHistory)
//        catBarsik.setMedicalHistory(barsikHistory);
//        dogRex.setMedicalHistory(rexHistory);
//        parrotKesha.setMedicalHistory(keshaHistory);
//
//        petRepository.save(catBarsik);
//        petRepository.save(dogRex);
//        petRepository.save(parrotKesha);
//
//        // Установление связей многие-ко-многим (Pet ↔ Owner)
//        // Барсик принадлежит Ивану и Марии
//        Set<Owner> barsikOwners = new HashSet<>();
//        barsikOwners.add(owner1);
//        barsikOwners.add(owner2);
//        catBarsik.setOwners(barsikOwners);
//
//        // Рекс принадлежит только Алексею
//        Set<Owner> rexOwners = new HashSet<>();
//        rexOwners.add(owner3);
//        dogRex.setOwners(rexOwners);
//
//        // Кеша принадлежит Ивану и Алексею
//        Set<Owner> keshaOwners = new HashSet<>();
//        keshaOwners.add(owner1);
//        keshaOwners.add(owner3);
//        parrotKesha.setOwners(keshaOwners);
//
//        // Обновление питомцев с установленными связями
//        petRepository.save(catBarsik);
//        petRepository.save(dogRex);
//        petRepository.save(parrotKesha);
//
//        // Установление обратных связей для специалистов
//        Set<Pet> smithPets = new HashSet<>();
//        smithPets.add(catBarsik);
//        smithPets.add(parrotKesha);
//        drSmith.setPets(smithPets);
//
//        Set<Pet> johnsonPets = new HashSet<>();
//        johnsonPets.add(dogRex);
//        drJohnson.setPets(johnsonPets);
//
//        specialistRepository.save(drSmith);
//        specialistRepository.save(drJohnson);
//
//        System.out.println("✅ Тестовые данные успешно загружены!");
//        System.out.println("🐱 Питомцы: " + petRepository.count());
//        System.out.println("👨 Хозяева: " + ownerRepository.count());
//        System.out.println("📋 Истории болезней: " + medicalHistoryRepository.count());
//        System.out.println("👨‍⚕️ Специалисты: " + specialistRepository.count());
//    }
//}