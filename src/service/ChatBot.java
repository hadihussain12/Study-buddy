package service;

public class ChatBot {
    public static String getResponse(String input) {
        input = input.toLowerCase();


        if (input.contains("water")) {
            return "Water is made of hydrogen and oxygen (H2O).";
        } else if (input.contains("gravity")) {
            return "Gravity is a force that pulls things to Earth.";
        } else {
            if (input.equals("what is energy?")) {
                return "Energy is the ability to do work.";
            } else if (input.equals("what is gravity?")) {
                return "Gravity is the force that pulls objects toward the Earth.";
            } else if (input.equals("what is a magnet?")) {
                return "A magnet is an object that attracts iron and some other materials.";
            } else if (input.equals("what causes day and night?")) {
                return "The rotation of Earth on its axis causes day and night.";
            }
            // 🔬 Matter and Chemistry
            else if (input.equals("what is water?")) {
                return "Water is a chemical substance with the formula H₂O.";}
                else if (input.equals("what is an element?")) return "A substance made of one type of atom.";
                else if (input.equals("what is a compound?")) return "Substance made from two or more elements.";
                else if (input.equals("what is rusting?")) return "Iron reacting with oxygen and water.";
                else if (input.equals("what is ph scale?")) return "Measures acidity/alkalinity (0‑14).";
                else if (input.equals("what ph is neutral?")) return "pH 7 is neutral.";
                else if (input.equals("what is acid?")) return "Substance with pH < 7.";
                else if (input.equals("what is base?")) return "Substance with pH > 7.";
                else if (input.equals("what is salt in chemistry?")) return "Compound from acid-base reaction.";
                else if (input.equals("what is glucose formula?")) return "C₆H₁₂O₆.";
                else if (input.equals("what is photosynthesis equation?")) return "6CO₂ + 6H₂O → C₆H₁₂O₆ + 6O₂.";
                else if (input.equals("what is chemical reaction?")) return "Process converting reactants to products.";
                else if (input.equals("what is catalysis?")) return "Speeding up reaction without being consumed.";
                else if (input.equals("what is chemical symbol for iron?")) return "Fe.";
                else if (input.equals("what is chemical symbol for potassium?")) return "K.";
                else if (input.equals("what is chemical symbol for helium?")) return "He.";
                else if (input.equals("what is chemical symbol for chlorine?")) return "Cl.";
                else if (input.equals("what is chemical formula for carbon dioxide?")) return "CO₂.";
                else if (input.equals("what is chemical symbol for hydrogen?")) return "H.";
                else if (input.equals("what is chemical symbol for nitrogen?")) return "N.";
                else if (input.equals("what is chemical symbol for oxygen?")) return "O.";
            else if (input.equals("what is an atom?")) {
                return "An atom is the smallest unit of matter.";
            } else if (input.equals("what is air made of?")) {
                return "Air is mostly nitrogen and oxygen.";
            } else if (input.equals("what is the boiling point of water?")) {
                return "Water boils at 100 degrees Celsius.";
            } else if (input.equals("what is the freezing point of water?")) {
                return "Water freezes at 0 degrees Celsius.";
            } else if (input.equals("what is an element?")) {
                return "An element is a pure substance made of only one type of atom.";
            } else if (input.equals("what is a compound?")) {
                return "A compound is a substance made from two or more elements chemically joined.";
            } else if (input.equals("what is rusting?")) {
                return "Rusting is the process where iron reacts with oxygen and water to form rust.";
            } else if (input.equals("what is an acid?")) {
                return "An acid is a substance that has a pH less than 7 and turns blue litmus red.";
            }
            // 🧍 Human Body and Biology
            else if (input.equals("what is the human body made of?")) {
                return "The human body is made of cells, tissues, and organs.";
            } else if (input.equals("what is a cell?")) {
                return "A cell is the basic unit of life.";
            } else if (input.equals("what is photosynthesis?")) {
                return "It is the process by which plants make food using sunlight.";
            } else if (input.equals("what is the largest organ in the human body?")) {
                return "The skin is the largest organ.";
            } else if (input.equals("what is dna?")) {
                return "DNA is the molecule that carries genetic instructions in living things.";
            } else if (input.equals("what is a virus?")) {
                return "A virus is a tiny infectious agent that can only reproduce inside living cells.";
            } else if (input.equals("how do plants breathe?")) {
                return "Plants take in carbon dioxide and release oxygen through small pores called stomata.";
            } else if (input.equals("what is the function of the heart?")) {
                return "The heart pumps blood throughout the body.";
            }
            else if (input.equals("what is a virus?")) {
                    return "A virus infects living cells to reproduce.";
                } else if (input.equals("what is photosynthesis?")) return "Plants make food using sunlight.";
                else if (input.equals("what is mitochondria?")) return "Powerhouse of the cell.";
                else if (input.equals("how many bones are in adult human body?")) return "206.";
                else if (input.equals("what is red blood cell function?")) return "Transports oxygen using hemoglobin.";
                else if (input.equals("where are white blood cells made?")) return "In bone marrow.";
                else if (input.equals("what is dna shape?")) return "Double helix.";
                else if (input.equals("what is a gene?")) return "Segment of DNA coding for a trait.";
                else if (input.equals("what is blood circulation?")) return "It is the flow of blood from heart to body.";
                else if (input.equals("what is vaccine?")) return "A vaccine helps your body fight a disease.";
                else if (input.equals("what is antibiotic?")) return "Medicine used to kill bacteria.";
                else if (input.equals("what is diabetes?")) return "A disease causing high blood sugar.";
                else if (input.equals("what is ecology?")) return "Study of relationships between organisms and environment.";
                else if (input.equals("what is habitat?")) return "Natural home of living things.";
                else if (input.equals("what is ecosystem?")) return "Community of organisms interacting with environment.";
                else if (input.equals("what is food chain?")) return "Series of organisms each eating the next.";
                else if (input.equals("what is decomposition?")) return "Breaking down dead matter into simpler form.";
                else if (input.equals("what is photosynthesis product?")) return "Glucose and oxygen.";
                else if (input.equals("what is glucose formula?")) return "C₆H₁₂O₆.";
                else if (input.equals("what is protein made of?")) return "Amino acids.";


                // ☀️ Space and Solar System
            else if (input.equals("what is the sun?")) {
                return "The sun is a star at the center of our solar system.";
            } else if (input.equals("what are the planets in our solar system?")) {
                return "Mercury, Venus, Earth, Mars, Jupiter, Saturn, Uranus, Neptune.";
            } else if (input.equals("what is an element?")) {
                return "An element is a pure substance made of only one type of atom.";
            } else if (input.equals("what is a compound?")) {
                return "A compound is a substance made from two or more elements chemically joined.";
            } else if (input.equals("what is rusting?")) {
                return "Rusting is the process where iron reacts with oxygen and water to form rust.";
            } else if (input.equals("what is an acid?")) {
                return "An acid is a substance that has a pH less than 7 and turns blue litmus red.";
            } else if (input.equals("what is the moon?")) {
                return "The Moon is Earth’s only natural satellite.";
            } else if (input.equals("how long does the earth take to orbit the sun?")) {
                return "It takes about 365.25 days for Earth to orbit the sun.";
            } else if (input.equals("what is a star?"))
            {
                return "A star is a ball of hot, glowing gases that gives off light and heat.";
            } else if (input.equals("what is a galaxy?")) {
                return "A galaxy is a large group of stars, gas, and dust held together by gravity.";}
            // 🔧 Physics
            else if (input.equals("what is friction?")) {
                return "Friction is the force that opposes motion between two surfaces in contact.";
            } else if (input.equals("what is light?")) {
                return "Light is a form of energy that helps us see.";
            } else if (input.equals("what is sound?")) {
                return "Sound is a vibration that travels through air or other mediums and is heard when it reaches a person’s ear.";
            } else if (input.equals("what is force?")) {
                return "A force is a push or pull that can change the motion of an object.";
            }
            else if (input.equals("what is the sun?")) return "Sun is the star at center of our solar system.";
            else if (input.equals("what are the planets in our solar system?")) return "Mercury, Venus, Earth, Mars, Jupiter, Saturn, Uranus, Neptune.";
            else if (input.equals("what is galaxy?")) return "A galaxy is a huge group of stars, gas, and dust.";
            else if (input.equals("what is universe?")) return "Everything that exists—space, time, matter.";
            else if (input.equals("what is moon?")) return "Earth’s only natural satellite.";
            else if (input.equals("what is asteroids?")) return "Small rocky bodies orbiting the Sun.";
            else if (input.equals("what is meteor?")) return "Chunks of rock that burn entering Earth’s atmosphere.";
            else if (input.equals("what is a comet?")) return "Ice, dust traveling around Sun in orbital path.";
            else if (input.equals("how long does earth take to orbit sun?")) return "About 365.25 days.";
            else if (input.equals("what planet has rings?")) return "Saturn.";
            else if (input.equals("which planet is red planet?")) return "Mars.";
            else if (input.equals("which planet is hottest?")) return "Venus.";
            // 🔧 Physics
            else if (input.equals("what is friction?")) {
                
                return "Friction is the force that opposes motion between two surfaces in contact.";
            } else if (input.equals("what is light?")) {
                return "Light is a form of energy that helps us see.";
            } else if (input.equals("what is sound?")) {
                return "Sound is a vibration that travels through air or other mediums and is heard when it reaches a person’s ear.";
            } else if (input.equals("what is force?")) {
                return "A force is a push or pull that can change the motion of an object.";
            }
            // 🌍 General Science (1–20)
            if (input.equals("what is water?")) return "Water is H₂O.";
            else if (input.equals("what is gravity?")) return "Gravity is the force that pulls objects toward Earth.";
            else if (input.equals("what is energy?")) return "Energy is the ability to do work.";
            else if (input.equals("what is photosynthesis?")) return "Photosynthesis is how plants make food using sunlight.";
            else if (input.equals("what is a magnet?")) return "A magnet attracts iron and some materials.";
            else if (input.equals("what causes day and night?")) return "Earth’s rotation causes day and night.";
            else if (input.equals("what is air made of?")) return "Air is mostly nitrogen and oxygen.";
            else if (input.equals("what is an atom?")) return "An atom is smallest unit of matter.";
            else if (input.equals("what is dna?")) return "DNA carries genetic instructions in living things.";
            else if (input.equals("how do plants breathe?")) return "Plants use stomata to exchange gases.";
            else if (input.equals("what is cell?")) return "A cell is the basic unit of life.";
            else if (input.equals("what is the human body made of?")) return "Body is made of cells, tissues, organs.";
            else if (input.equals("what is the function of the heart?")) return "It pumps blood throughout the body.";
            else if (input.equals("what is the largest organ in the human body?")) return "The skin.";
            else if (input.equals("what is the boiling point of water?")) return "100 °C at sea level.";
            else if (input.equals("what is the freezing point of water?")) return "0 °C.";
            else if (input.equals("what is the chemical symbol for water?")) return "H₂O.";
            else if (input.equals("what is the chemical symbol for gold?")) return "Au.";
            else if (input.equals("what is the chemical symbol for sodium chloride?")) return "NaCl.";
            else if (input.equals("what is the most abundant gas in Earth’s atmosphere?")) return "Nitrogen (~78%).";


                // Check if learned
                String learned = LearnService.getLearnedAnswer(input);
                if (learned != null) {
                    return learned;
                } else {
                    return "I'm still learning. You can teach me!";
                }
            }
        }
    }