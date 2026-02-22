class Hospital {

    static String[] findDoctorsBySpecialization(String specialization) {

        if (specialization == "Cardiac Sciences") {
            return new String[]{
                "Dr Kavya Mishra",
                "Dr Meera Mishra",
                "Dr Arun Patel",
                "Dr Priya Singh",
                "Dr Arun Reddy",
                "Dr Neha Mishra",
                "Dr Rohit Verma",
                "Dr Ananya Singh",
                "Dr Kiran Patel",
                "Dr Divya Singh",
                "Dr Ananya Kapoor",
                "Dr Suresh Kulkarni",
                "Dr Kavya Gupta",
                "Dr Divya Joshi",
                "Dr Rahul Gupta"
            };
        }

        else if (specialization == "Dental Science") {
            return new String[]{
                "Dr Amit Das",
                "Dr Priya Singh",
                "Dr Sneha Menon",
                "Dr Vikram Bansal",
                "Dr Vikram Malhotra",
                "Dr Varun Chopra",
                "Dr Tejas Mishra",
                "Dr Sneha Joshi",
                "Dr Ananya Reddy",
                "Dr Divya Kapoor",
                "Dr Tejas Kapoor",
                "Dr Vikram Menon",
                "Dr Tejas Menon",
                "Dr Arun Kulkarni",
                "Dr Meera Shetty"
            };
        }

        else if (specialization == "Dermatology") {
            return new String[]{
                "Dr Suresh Joshi",
                "Dr Swathi Kapoor",
                "Dr Vikram Shetty",
                "Dr Amit Reddy",
                "Dr Nikhil Mehta",
                "Dr Ananya Gupta",
                "Dr Pooja Sharma",
                "Dr Varun Joshi",
                "Dr Priya Kapoor",
                "Dr Pooja Rao",
                "Dr Rohit Bansal",
                "Dr Amit Mehta",
                "Dr Divya Mishra",
                "Dr Rahul Kapoor",
                "Dr Divya Verma"
            };
        }

        else if (specialization == "Diabetology") {
            return new String[]{
                "Dr Amit Nair",
                "Dr Suresh Verma",
                "Dr Swathi Kapoor",
                "Dr Priya Iyer",
                "Dr Rohit Mishra",
                "Dr Ananya Das",
                "Dr Ramesh Reddy",
                "Dr Swathi Sharma",
                "Dr Amit Verma",
                "Dr Priya Reddy",
                "Dr Sneha Verma",
                "Dr Rahul Joshi",
                "Dr Rohit Sharma",
                "Dr Suresh Iyer",
                "Dr Vikram Mishra"
            };
        }

        else if (specialization == "ENT") {
            return new String[]{
                "Dr Priya Mehta",
                "Dr Ananya Patel",
                "Dr Neha Verma",
                "Dr Meera Bansal",
                "Dr Ananya Sharma",
                "Dr Vikram Bansal",
                "Dr Priya Sharma",
                "Dr Rohit Iyer",
                "Dr Nikhil Bansal",
                "Dr Rahul Verma",
                "Dr Ananya Kulkarni",
                "Dr Rohit Verma",
                "Dr Swathi Patel",
                "Dr Vikram Nair",
                "Dr Pooja Joshi"
            };
        }

        else if (specialization == "Emergency and Trauma") {
            return new String[]{
                "Dr Kiran Verma",
                "Dr Divya Gupta",
                "Dr Kiran Kulkarni",
                "Dr Sneha Patel",
                "Dr Varun Sharma",
                "Dr Suresh Sharma",
                "Dr Nikhil Patel",
                "Dr Sneha Rao",
                "Dr Sneha Kulkarni",
                "Dr Ramesh Verma",
                "Dr Ananya Gupta",
                "Dr Kiran Gupta",
                "Dr Amit Patel",
                "Dr Kiran Joshi",
                "Dr Neha Verma"
            };
        }

        else if (specialization == "Foetal Medicine") {
            return new String[]{
                "Dr Neha Bansal",
                "Dr Varun Verma",
                "Dr Rahul Verma",
                "Dr Vikram Kapoor",
                "Dr Rahul Patel",
                "Dr Ramesh Verma",
                "Dr Arun Malhotra",
                "Dr Priya Shetty",
                "Dr Nikhil Mehta",
                "Dr Varun Bansal",
                "Dr Tejas Bansal",
                "Dr Suresh Chopra",
                "Dr Divya Rao",
                "Dr Divya Gupta",
                "Dr Arun Gupta"
            };
        }

        else if (specialization == "Gastroenterology") {
            return new String[]{
                "Dr Amit Kulkarni",
                "Dr Nikhil Singh",
                "Dr Kiran Rao",
                "Dr Swathi Patel",
                "Dr Tejas Singh",
                "Dr Rahul Reddy",
                "Dr Amit Gupta",
                "Dr Swathi Singh",
                "Dr Kavya Menon",
                "Dr Nikhil Iyer",
                "Dr Swathi Rao",
                "Dr Rohit Mishra",
                "Dr Sneha Bansal",
                "Dr Vikram Reddy",
                "Dr Kavya Singh"
            };
        }

        else if (specialization == "General Surgery") {
            return new String[]{
                "Dr Nikhil Gupta",
                "Dr Suresh Kulkarni",
                "Dr Vikram Chopra",
                "Dr Tejas Gupta",
                "Dr Rohit Rao",
                "Dr Rohit Shetty",
                "Dr Vikram Mishra",
                "Dr Meera Kapoor",
                "Dr Priya Joshi",
                "Dr Rohit Iyer",
                "Dr Arun Malhotra",
                "Dr Meera Singh",
                "Dr Tejas Mehta",
                "Dr Nikhil Malhotra",
                "Dr Suresh Menon"
            };
        }

        else if (specialization == "Haematology") {
            return new String[]{
                "Dr Swathi Sharma",
                "Dr Meera Rao",
                "Dr Sneha Bansal",
                "Dr Rahul Das",
                "Dr Rahul Bansal",
                "Dr Amit Mishra",
                "Dr Suresh Iyer",
                "Dr Kiran Mehta",
                "Dr Suresh Malhotra",
                "Dr Kiran Joshi",
                "Dr Suresh Chopra",
                "Dr Swathi Chopra",
                "Dr Nikhil Gupta",
                "Dr Swathi Bansal",
                "Dr Ramesh Kapoor"
            };
        }

        else if (specialization == "Infectious Diseases") {
            return new String[]{
                "Dr Pooja Rao",
                "Dr Pooja Mishra",
                "Dr Tejas Kapoor",
                "Dr Meera Bansal",
                "Dr Divya Kapoor",
                "Dr Sneha Iyer",
                "Dr Kiran Nair",
                "Dr Suresh Chopra",
                "Dr Rahul Menon",
                "Dr Suresh Menon",
                "Dr Priya Shetty",
                "Dr Meera Menon",
                "Dr Kavya Reddy",
                "Dr Pooja Iyer",
                "Dr Varun Malhotra"
            };
        }

        else if (specialization == "Infertility Medicine") {
            return new String[]{
                "Dr Suresh Mehta",
                "Dr Ramesh Joshi",
                "Dr Nikhil Menon",
                "Dr Neha Gupta",
                "Dr Ramesh Verma",
                "Dr Suresh Singh",
                "Dr Divya Nair",
                "Dr Swathi Gupta",
                "Dr Ananya Gupta",
                "Dr Swathi Verma",
                "Dr Tejas Shetty",
                "Dr Ramesh Reddy",
                "Dr Tejas Mehta",
                "Dr Arun Menon",
                "Dr Rahul Bansal"
            };
        }

        else if (specialization == "Internal Medicine") {
            return new String[]{
                "Dr Sneha Kapoor",
                "Dr Ramesh Rao",
                "Dr Neha Chopra",
                "Dr Rohit Rao",
                "Dr Swathi Menon",
                "Dr Rahul Chopra",
                "Dr Tejas Patel",
                "Dr Kiran Shetty",
                "Dr Neha Kulkarni",
                "Dr Varun Iyer",
                "Dr Ramesh Mishra",
                "Dr Tejas Kulkarni",
                "Dr Neha Verma",
                "Dr Ananya Reddy",
                "Dr Amit Bansal"
            };
        }

        else if (specialization == "Mental Health") {
            return new String[]{
                "Dr Varun Verma",
                "Dr Neha Rao",
                "Dr Ramesh Sharma",
                "Dr Pooja Nair",
                "Dr Rohit Iyer",
                "Dr Amit Mishra",
                "Dr Ananya Nair",
                "Dr Ananya Menon",
                "Dr Nikhil Chopra",
                "Dr Arun Sharma",
                "Dr Varun Rao",
                "Dr Rohit Gupta",
                "Dr Neha Singh",
                "Dr Nikhil Patel",
                "Dr Varun Kapoor"
            };
        }

        else if (specialization == "Nephrology") {
            return new String[]{
                "Dr Sneha Kapoor",
                "Dr Swathi Shetty",
                "Dr Rahul Mehta",
                "Dr Divya Kapoor",
                "Dr Tejas Verma",
                "Dr Arun Iyer",
                "Dr Kiran Menon",
                "Dr Kavya Iyer",
                "Dr Divya Joshi",
                "Dr Rahul Chopra",
                "Dr Neha Patel",
                "Dr Tejas Gupta",
                "Dr Varun Kulkarni",
                "Dr Varun Das",
                "Dr Meera Joshi"
            };
        }

        else if (specialization == "Neurology") {
            return new String[]{
                "Dr Rohit Sharma",
                "Dr Suresh Sharma",
                "Dr Swathi Das",
                "Dr Pooja Mehta",
                "Dr Suresh Nair",
                "Dr Neha Kulkarni",
                "Dr Vikram Gupta",
                "Dr Ramesh Sharma",
                "Dr Arun Reddy",
                "Dr Meera Shetty",
                "Dr Neha Menon",
                "Dr Ramesh Bansal",
                "Dr Tejas Mishra",
                "Dr Sneha Das",
                "Dr Ananya Iyer"
            };
        }

        else if (specialization == "Neurosurgery") {
            return new String[]{
                "Dr Varun Das",
                "Dr Varun Kulkarni",
                "Dr Swathi Mishra",
                "Dr Sneha Verma",
                "Dr Arun Malhotra",
                "Dr Swathi Nair",
                "Dr Rahul Chopra",
                "Dr Pooja Mehta",
                "Dr Ananya Gupta",
                "Dr Sneha Joshi",
                "Dr Swathi Singh",
                "Dr Divya Menon",
                "Dr Rahul Iyer",
                "Dr Divya Kulkarni",
                "Dr Kavya Chopra"
            };
        }

        else if (specialization == "Obstetrics and Gynaecology") {
            return new String[]{
                "Dr Suresh Chopra",
                "Dr Kavya Iyer",
                "Dr Neha Mishra",
                "Dr Rohit Chopra",
                "Dr Swathi Chopra",
                "Dr Vikram Joshi",
                "Dr Ananya Joshi",
                "Dr Ramesh Kapoor",
                "Dr Ramesh Singh",
                "Dr Sneha Chopra",
                "Dr Kiran Patel",
                "Dr Ramesh Joshi",
                "Dr Neha Shetty",
                "Dr Nikhil Singh",
                "Dr Kiran Nair"
            };
        }

        else if (specialization == "Oncology") {
            return new String[]{
                "Dr Meera Sharma",
                "Dr Vikram Shetty",
                "Dr Swathi Das",
                "Dr Ananya Singh",
                "Dr Neha Patel",
                "Dr Kavya Menon",
                "Dr Vikram Gupta",
                "Dr Divya Gupta",
                "Dr Rahul Reddy",
                "Dr Suresh Iyer",
                "Dr Pooja Sharma",
                "Dr Kavya Sharma",
                "Dr Rohit Rao",
                "Dr Sneha Mishra",
                "Dr Nikhil Joshi"
            };
        }

        else if (specialization == "Ophthalmology") {
            return new String[]{
                "Dr Ramesh Mehta",
                "Dr Swathi Nair",
                "Dr Vikram Das",
                "Dr Swathi Chopra",
                "Dr Varun Joshi",
                "Dr Vikram Iyer",
                "Dr Arun Verma",
                "Dr Ramesh Shetty",
                "Dr Nikhil Mehta",
                "Dr Tejas Joshi",
                "Dr Kiran Chopra",
                "Dr Neha Nair",
                "Dr Rahul Gupta",
                "Dr Kiran Kulkarni",
                "Dr Arun Mishra"
            };
        }

        else if (specialization == "Organ Transplant") {
            return new String[]{
                "Dr Nikhil Patel",
                "Dr Suresh Das",
                "Dr Suresh Rao",
                "Dr Kiran Rao",
                "Dr Arun Gupta",
                "Dr Sneha Menon",
                "Dr Ananya Chopra",
                "Dr Kiran Kapoor",
                "Dr Rahul Kapoor",
                "Dr Kiran Iyer",
                "Dr Ananya Nair",
                "Dr Vikram Iyer",
                "Dr Tejas Kapoor",
                "Dr Kiran Das",
                "Dr Amit Rao"
            };
        }

        else if (specialization == "Orthopaedics") {
            return new String[]{
                "Dr Rohit Kulkarni",
                "Dr Nikhil Kulkarni",
                "Dr Ramesh Kulkarni",
                "Dr Rohit Nair",
                "Dr Vikram Reddy",
                "Dr Priya Mehta",
                "Dr Sneha Joshi",
                "Dr Priya Mishra",
                "Dr Rahul Shetty",
                "Dr Neha Shetty",
                "Dr Suresh Kulkarni",
                "Dr Pooja Chopra",
                "Dr Arun Mehta",
                "Dr Vikram Kulkarni",
                "Dr Pooja Singh"
            };
        }

        else if (specialization == "Paediatrics") {
            return new String[]{
                "Dr Nikhil Joshi",
                "Dr Amit Reddy",
                "Dr Divya Bansal",
                "Dr Kavya Patel",
                "Dr Tejas Kulkarni",
                "Dr Amit Singh",
                "Dr Swathi Iyer",
                "Dr Sneha Mehta",
                "Dr Rahul Singh",
                "Dr Meera Iyer",
                "Dr Tejas Joshi",
                "Dr Sneha Kulkarni",
                "Dr Kiran Menon",
                "Dr Arun Singh",
                "Dr Rohit Nair"
            };
        }

        else if (specialization == "Physiotherapy") {
            return new String[]{
                "Dr Priya Joshi",
                "Dr Rahul Malhotra",
                "Dr Varun Nair",
                "Dr Neha Singh",
                "Dr Nikhil Joshi",
                "Dr Varun Singh",
                "Dr Neha Verma",
                "Dr Kavya Joshi",
                "Dr Ananya Malhotra",
                "Dr Pooja Kulkarni",
                "Dr Swathi Mishra",
                "Dr Meera Menon",
                "Dr Ananya Nair",
                "Dr Meera Reddy",
                "Dr Varun Mehta"
            };
        }

        else if (specialization == "Plastic Surgery") {
            return new String[]{
                "Dr Rohit Gupta",
                "Dr Sneha Menon",
                "Dr Kavya Das",
                "Dr Vikram Rao",
                "Dr Nikhil Shetty",
                "Dr Ramesh Verma",
                "Dr Vikram Mehta",
                "Dr Kiran Kulkarni",
                "Dr Rahul Kulkarni",
                "Dr Pooja Reddy",
                "Dr Vikram Das",
                "Dr Ananya Rao",
                "Dr Tejas Nair",
                "Dr Swathi Verma",
                "Dr Rahul Gupta"
            };
        }

        else if (specialization == "Pulmonology") {
            return new String[]{
                "Dr Divya Kapoor",
                "Dr Rahul Iyer",
                "Dr Varun Kapoor",
                "Dr Pooja Mehta",
                "Dr Vikram Gupta",
                "Dr Tejas Sharma",
                "Dr Kavya Nair",
                "Dr Neha Reddy",
                "Dr Tejas Menon",
                "Dr Varun Mehta",
                "Dr Divya Iyer",
                "Dr Rohit Sharma",
                "Dr Meera Shetty",
                "Dr Varun Menon",
                "Dr Vikram Rao"
            };
        }

        else if (specialization == "Radiology") {
            return new String[]{
                "Dr Meera Joshi",
                "Dr Divya Malhotra",
                "Dr Suresh Verma",
                "Dr Divya Patel",
                "Dr Rahul Kapoor",
                "Dr Swathi Das",
                "Dr Amit Menon",
                "Dr Meera Mehta",
                "Dr Divya Iyer",
                "Dr Arun Singh",
                "Dr Kavya Malhotra",
                "Dr Priya Mishra",
                "Dr Kiran Mishra",
                "Dr Rohit Rao",
                "Dr Varun Bansal"
            };
        }

        else if (specialization == "Rheumatology") {
            return new String[]{
                "Dr Ramesh Shetty",
                "Dr Rohit Reddy",
                "Dr Meera Das",
                "Dr Meera Mehta",
                "Dr Divya Shetty",
                "Dr Amit Joshi",
                "Dr Ananya Chopra",
                "Dr Varun Mishra",
                "Dr Swathi Verma",
                "Dr Arun Reddy",
                "Dr Ananya Mehta",
                "Dr Tejas Joshi",
                "Dr Pooja Reddy",
                "Dr Rahul Malhotra",
                "Dr Kavya Patel"
            };
        }

        else if (specialization == "Thoracic Surgery") {
            return new String[]{
                "Dr Arun Das",
                "Dr Arun Rao",
                "Dr Priya Joshi",
                "Dr Sneha Sharma",
                "Dr Meera Mishra",
                "Dr Vikram Patel",
                "Dr Swathi Malhotra",
                "Dr Swathi Kapoor",
                "Dr Pooja Shetty",
                "Dr Rohit Joshi",
                "Dr Kavya Verma",
                "Dr Kavya Gupta",
                "Dr Neha Reddy",
                "Dr Priya Iyer",
                "Dr Tejas Singh"
            };
        }

        else if (specialization == "Transfusion Medicine") {
            return new String[]{
                "Dr Ramesh Sharma",
                "Dr Sneha Joshi",
                "Dr Varun Iyer",
                "Dr Tejas Malhotra",
                "Dr Nikhil Verma",
                "Dr Rohit Iyer",
                "Dr Swathi Das",
                "Dr Pooja Nair",
                "Dr Priya Das",
                "Dr Suresh Nair",
                "Dr Tejas Rao",
                "Dr Vikram Kulkarni",
                "Dr Sneha Verma",
                "Dr Pooja Mishra",
                "Dr Rahul Shetty"
            };
        }

        else if (specialization == "Urology") {
            return new String[]{
                "Dr Suresh Patel",
                "Dr Arun Verma",
                "Dr Pooja Mishra",
                "Dr Kavya Kapoor",
                "Dr Sneha Mehta",
                "Dr Divya Reddy",
                "Dr Varun Singh",
                "Dr Neha Kulkarni",
                "Dr Ananya Gupta",
                "Dr Ramesh Verma",
                "Dr Varun Bansal",
                "Dr Ramesh Patel",
                "Dr Suresh Reddy",
                "Dr Rahul Kulkarni",
                "Dr Varun Kapoor"
            };
        }

        else if (specialization == "Endocrine Surgery") {
            return new String[]{
                "Dr Kavya Bansal",
                "Dr Arun Kapoor",
                "Dr Kavya Chopra",
                "Dr Tejas Mishra",
                "Dr Rohit Singh",
                "Dr Rahul Chopra",
                "Dr Rahul Verma",
                "Dr Suresh Singh",
                "Dr Nikhil Das",
                "Dr Meera Rao",
                "Dr Suresh Bansal",
                "Dr Meera Kapoor",
                "Dr Swathi Joshi",
                "Dr Rohit Malhotra",
                "Dr Rahul Nair"
            };
        }

        else if (specialization == "Vascular Surgery") {
            return new String[]{
                "Dr Pooja Das",
                "Dr Kiran Mehta",
                "Dr Priya Mishra",
                "Dr Suresh Sharma",
                "Dr Tejas Reddy",
                "Dr Rohit Gupta",
                "Dr Amit Reddy",
                "Dr Divya Singh",
                "Dr Meera Chopra",
                "Dr Amit Chopra",
                "Dr Suresh Reddy",
                "Dr Arun Malhotra",
                "Dr Nikhil Gupta",
                "Dr Varun Iyer",
                "Dr Ramesh Das"
            };
        }

        else if (specialization == "Liver Transplant") {
            return new String[]{
                "Dr Tejas Iyer",
                "Dr Vikram Iyer",
                "Dr Kavya Chopra",
                "Dr Priya Singh",
                "Dr Amit Shetty",
                "Dr Varun Das",
                "Dr Meera Kapoor",
                "Dr Pooja Iyer",
                "Dr Divya Kapoor",
                "Dr Rahul Mehta",
                "Dr Varun Reddy",
                "Dr Priya Kulkarni",
                "Dr Priya Joshi",
                "Dr Kiran Mishra",
                "Dr Divya Das"
            };
        }

        else if (specialization == "Palliative Medicine") {
            return new String[]{
                "Dr Rahul Reddy",
                "Dr Suresh Rao",
                "Dr Varun Mishra",
                "Dr Suresh Das",
                "Dr Kiran Nair",
                "Dr Sneha Das",
                "Dr Neha Sharma",
                "Dr Kiran Joshi",
                "Dr Kavya Rao",
                "Dr Kavya Shetty",
                "Dr Suresh Menon",
                "Dr Rohit Joshi",
                "Dr Rohit Sharma",
                "Dr Kiran Sharma",
                "Dr Divya Joshi"
            };
        }

        else if (specialization == "Medical Genetics") {
            return new String[]{
                "Dr Nikhil Patel",
                "Dr Rohit Das",
                "Dr Vikram Malhotra",
                "Dr Kavya Das",
                "Dr Rahul Bansal",
                "Dr Kavya Mehta",
                "Dr Sneha Singh",
                "Dr Kavya Kapoor",
                "Dr Kavya Joshi",
                "Dr Amit Gupta",
                "Dr Pooja Shetty",
                "Dr Rahul Rao",
                "Dr Pooja Joshi",
                "Dr Nikhil Chopra",
                "Dr Suresh Malhotra"
            };
        }

        else if (specialization == "Pain Management") {
            return new String[]{
                "Dr Rohit Menon",
                "Dr Divya Chopra",
                "Dr Rohit Mehta",
                "Dr Rahul Singh",
                "Dr Amit Rao",
                "Dr Tejas Sharma",
                "Dr Rahul Menon",
                "Dr Rohit Verma",
                "Dr Neha Sharma",
                "Dr Kavya Rao",
                "Dr Tejas Bansal",
                "Dr Varun Menon",
                "Dr Priya Malhotra",
                "Dr Divya Singh",
                "Dr Meera Sharma"
            };
        }

        else if (specialization == "Geriatric Medicine") {
            return new String[]{
                "Dr Varun Gupta",
                "Dr Neha Bansal",
                "Dr Varun Sharma",
                "Dr Neha Sharma",
                "Dr Arun Joshi",
                "Dr Sneha Gupta",
                "Dr Rahul Sharma",
                "Dr Swathi Mehta",
                "Dr Pooja Singh",
                "Dr Nikhil Patel",
                "Dr Arun Chopra",
                "Dr Rohit Gupta",
                "Dr Tejas Kapoor",
                "Dr Pooja Chopra",
                "Dr Priya Malhotra"
            };
        }

        else if (specialization == "Critical Care") {
            return new String[]{
                "Dr Divya Rao",
                "Dr Varun Kulkarni",
                "Dr Suresh Joshi",
                "Dr Ramesh Bansal",
                "Dr Meera Iyer",
                "Dr Sneha Kapoor",
                "Dr Suresh Reddy",
                "Dr Suresh Malhotra",
                "Dr Amit Joshi",
                "Dr Priya Chopra",
                "Dr Kavya Sharma",
                "Dr Kavya Malhotra",
                "Dr Suresh Rao",
                "Dr Rohit Shetty",
                "Dr Kavya Rao"
            };
        }

        else if (specialization == "Nuclear Medicine") {
            return new String[]{
                "Dr Ramesh Chopra",
                "Dr Neha Mishra",
                "Dr Priya Mishra",
                "Dr Tejas Shetty",
                "Dr Ananya Singh",
                "Dr Swathi Gupta",
                "Dr Kiran Gupta",
                "Dr Sneha Kapoor",
                "Dr Kavya Sharma",
                "Dr Suresh Shetty",
                "Dr Meera Mishra",
                "Dr Neha Kapoor",
                "Dr Kavya Kulkarni",
                "Dr Ananya Mehta",
                "Dr Meera Das"
            };
        }

        else if (specialization == "Support Specialties") {
            return new String[]{
                "Dr Neha Chopra",
                "Dr Varun Patel",
                "Dr Ananya Menon",
                "Dr Priya Malhotra",
                "Dr Rohit Bansal",
                "Dr Nikhil Iyer",
                "Dr Meera Singh",
                "Dr Priya Das",
                "Dr Divya Gupta",
                "Dr Varun Verma",
                "Dr Ananya Nair",
                "Dr Kiran Patel",
                "Dr Varun Chopra",
                "Dr Rohit Verma",
                "Dr Varun Reddy"
            };
        }

        else {
            System.out.println("Specialization not found");
            return new String[0];
        }
    }

    static void displayDoctors(String[] doctors) {
        for (int i = 0; i < doctors.length; i++) {
            System.out.println(doctors[i]);
        }
    }
}