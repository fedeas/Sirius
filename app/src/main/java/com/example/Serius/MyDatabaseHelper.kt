package com.example.Serius
import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.ContentValues.TAG
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log
import java.sql.SQLException


class MyDatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "MyDatabase.db"
        private const val DATABASE_VERSION = 1
    }

    override fun onCreate(db: SQLiteDatabase?) {
        db?.execSQL(
            "CREATE TABLE IF NOT EXISTS player " +
                    "(u_name TEXT,u_password TEXT,u_score INTEGER)"
        )
        db?.execSQL(
            "CREATE TABLE IF NOT EXISTS playerGrLang " +
                    "(u_name TEXT,u_password TEXT,u_score INTEGER)"
        )
        db?.execSQL(
            "CREATE TABLE IF NOT EXISTS playerEugr " +
                    "(u_name TEXT,u_password TEXT,u_score INTEGER)"
        )
        db?.execSQL(
            "CREATE TABLE IF NOT EXISTS playerEuen " +
                    "(u_name TEXT,u_password TEXT,u_score INTEGER)"
        )
        db?.execSQL(
            "CREATE TABLE IF NOT EXISTS playerGrGr " +
                    "(u_name TEXT,u_password TEXT,u_score INTEGER)"
        )
        db?.execSQL(
            "CREATE TABLE IF NOT EXISTS playerGrEn " +
                    "(u_name TEXT,u_password TEXT,u_score INTEGER)"
        )
        db?.execSQL(
            "CREATE TABLE IF NOT EXISTS grHistory_en " +
                    "(id INTEGER PRIMARY KEY AUTOINCREMENT,question TEXT, optionOne TEXT,optionTwo TEXT,optionThree TEXT,optionFour TEXT,optionFive TEXT,correctAns INTEGER)"
        )
        db?.execSQL(
            "CREATE TABLE IF NOT EXISTS grHistory_gr " +
                    "(id INTEGER PRIMARY KEY AUTOINCREMENT,question TEXT, optionOne TEXT,optionTwo TEXT,optionThree TEXT,optionFour TEXT,optionFive TEXT,correctAns INTEGER)"
        )

        db?.execSQL(
            "CREATE TABLE IF NOT EXISTS europeanHistory_en " +
                    "(id INTEGER PRIMARY KEY AUTOINCREMENT,question TEXT,explanation TEXT, optionOne TEXT,optionTwo TEXT,correctAns INTEGER)"
        )
        db?.execSQL(
            "CREATE TABLE IF NOT EXISTS europeanHistory_gr " +
                    "(id INTEGER PRIMARY KEY AUTOINCREMENT,question TEXT,explanations TEXT, optionOne TEXT,optionTwo TEXT,correctAns INTEGER)"
        )
        db?.execSQL(
            "CREATE TABLE IF NOT EXISTS grLang_spell " +
                    "(id INTEGER PRIMARY KEY AUTOINCREMENT,question TEXT,explanation TEXT, optionOne TEXT,optionTwo TEXT,optionThree TEXT,optionFour TEXT,optionFive TEXT,correctAns INTEGER)"
        )
        db?.execSQL(
            "CREATE TABLE IF NOT EXISTS grLang_semantics " +
                    "(id INTEGER PRIMARY KEY AUTOINCREMENT,question TEXT,explanation TEXT, optionOne TEXT,optionTwo TEXT,optionThree TEXT,optionFour TEXT,optionFive TEXT,correctAns INTEGER)"
        )
        db?.execSQL(
            "CREATE TABLE IF NOT EXISTS grLang_proverb " +
                    "(id INTEGER PRIMARY KEY AUTOINCREMENT,question TEXT,explanation TEXT, optionOne TEXT,optionTwo TEXT,optionThree TEXT,optionFour TEXT,optionFive TEXT,correctAns INTEGER)"
        )
        db?.execSQL(
            "CREATE TABLE IF NOT EXISTS create_new_gr " +
                    "(id INTEGER PRIMARY KEY AUTOINCREMENT,sName TEXT, question TEXT, optionOne TEXT,optionTwo TEXT,optionThree TEXT,optionFour TEXT,optionFive TEXT,correctAns INTEGER,name TEXT)"
        )
        db?.execSQL(
            "CREATE TABLE IF NOT EXISTS create_new_en " +
                    "(id INTEGER PRIMARY KEY AUTOINCREMENT,sName TEXT, question TEXT, optionOne TEXT,optionTwo TEXT,optionThree TEXT,optionFour TEXT,optionFive TEXT,correctAns INTEGER,name TEXT)"
        )



        val values1 = ContentValues().apply {
            put(
                "question",
                "Η πολιορκία της Κωνσταντινούπολης ξεκίνησε στις 6 Απριλίου 1453 και διήρκησε 3 ημέρες"
            )
            put("optionOne", "Α. Σωστό")
            put("optionTwo", "Β. Λάθος")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns", 2)
        }
        val values2 = ContentValues().apply {
            put("question", "Οι Δημογέροντες κατά την Οθωμανική περίοδο επιλαμβάνονταν")
            put("optionOne", "Α. Ποινικών δικαστικών υποθέσεων")
            put("optionTwo", "Β. Αστικών Δικαστικών Υποθέσεων")
            put("optionThree", "Γ.  Όλων  των δικαστικών υποθέσεων")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns", 1)
        }
        val values3 = ContentValues().apply {
            put(
                "question",
                "Ο θεσμός των ελληνορθόδοξων κοινοτήτων κατά τη διάρκεια της Οθωμανικής περιόδου "
            )
            put(
                "optionOne",
                "Α. Δεν κατάφερε να περιορίσει τις καταχρήσεις των Οθωμανών και τις εξωτερικές παρεμβάσεις"
            )
            put(
                "optionTwo",
                "Β. Βοήθησε το ελληνικό στοιχείο να αντιμετωπίζει μεμονωμένα τα προβλήματα του"
            )
            put(
                "optionThree",
                "Γ. Καλλιέργησε τη συλλογικότητα αλλά δεν εξασφάλισε  την επικοινωνία ανάμεσα στους υπόδουλους Έλληνες"
            )
            put(
                "optionFour",
                "Δ. Πρόσφερε πολιτική αυτονομία και οικονομική ανάπτυξη στους υπόδουλους Έλληνες"
            )
            putNull("optionFive")
            put("correctAns", 4)
        }
        val values4 = ContentValues().apply {
            put("correctAns", 1)
            putNull("optionFive")
            putNull("optionFour")
            put("optionOne", "Α. Οι Έλληνες  υπήρξαν «δορυάλωτοι δούλοι»")
            put("optionThree", "Γ. Είχαν αποδεχθεί την εξουσία του κυριάρχου τους")
            put(
                "optionTwo",
                "Β. Είχαν ενσωματωθεί στην Οθωμανική Αυτοκρατορία  ως οργανικό μέρος της πολιτείας των κατακτητών"
            )
            put("question", "Η Επανάσταση των Ελλήνων ήταν νόμιμη γιατί:")
        }
        val values5 = ContentValues().apply {
            put("question", "Η ανεξάρτητη Ελλάδα του 1832 ήταν τόσο ανεξάρτητη όσο της επέτρεπε")
            put("optionOne", "Α.  Το Πατριαρχείο ")
            put("optionTwo", "Β. Η γεωπολιτική της θέση")
            put("optionThree", "Γ. Οι σύνοικοι Βαλκανικοί λαοί ")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns", 2)
        }
        val values6 = ContentValues().apply {
            put("correctAns", 1)

            putNull("optionFive")
            put("optionFour", "Δ. επέβαλε αυστηρά φορολογικά μέτρα ")
            put("optionOne", "Α. επέδειξε έλλειψη νομιμφροσύνης προς αυτές")
            put(
                "optionThree",
                "Γ. παρέμεινε απαθής στην οικονομική και κοινωνική δυσχέρεια του ελληνικού λαού"
            )
            put(
                "optionTwo",
                "Β. απέρριψε τις προτάσεις συνεργασίας τους για την από κοινού εφαρμογή της αλυτρωτικής πολιτικής"
            )
            put("question", "Ο βασιλιάς Όθων κατηγορήθηκε από τις Μεγάλες Δυνάμεις διότι:")
        }
        val values7 = ContentValues().apply {
            put("correctAns", 1)

            putNull("optionFive")
            putNull("optionFour")
            put(
                "optionOne",
                "Α. Ο βασιλιάς Κωνσταντίνος  ενεπλάκη  στην άσκηση της εξωτερικής πολιτικής της Ελλάδας"
            )
            put("optionThree", "Γ. Σε καμία περίπτωση δεν παραβιάστηκε το  ελληνικό Συνταγμα")
            put(
                "optionTwo",
                "Β. Εκδηλώθηκε εξέγερση των Ελλήνων αξιωματικών του στρατού κατά του βασιλιά Κωνσταντίνου"
            )
            put(
                "question",
                "Κατά τον Εθνικό Διχασμό πραγματοποιήθηκε η παραβίαση του Ελληνικού Συντάγματος όταν:"
            )
        }
        val values8 = ContentValues().apply {
            put("correctAns", 4)

            put("optionFive", "Ε. Τίποτα από τα παραπάνω")
            put("optionFour", "Δ. Σφαγή, πυρπόληση, λεηλασία άμαχων μουσουλμάνων κατοίκων")
            put("optionOne", "Α. Βομβαρδισμούς ανοχύρωτων ελληνικών χωριών")
            put("optionThree", "Γ.  Λεηλασία  ελληνικών και εβραϊκών καταστημάτων")
            put("optionTwo", "Β. Πυρπόληση γυναικών και παιδιών μέσα σε εκκλησίες")
            put(
                "question",
                "Κατά την εκστρατεία στη Μικρά Ασία ο ελληνικός στρατός διέπραξε τις  παρακάτω βιαιοπραγίες σε βάρος του μουσουλμανικού πληθυσμού:"
            )
        }
        val values9 = ContentValues().apply {
            put("correctAns", 1)

            put(
                "optionFive",
                "Ε. Ο Βασιλιάς Κωνσταντίνος γιατί επεδίωκε την κατάκτηση της Κωνσταντινούπολης"
            )
            put("optionFour", "Δ. Η πρωτοφανής πολιτική μυωπία των Τούρκων πρωταγωνιστών")
            put("optionOne", "Α. Η δομική παράμετρος  της Μεγάλης Ιδέας")
            put("optionThree", "Γ.  Η μη τυχοδιωκτική πολιτική του Ελ. Βενιζέλου")
            put("optionTwo", "Β. Τα κοινωνικά συμφέροντα των Μεγάλων Δυνάμεων")
            put(
                "question",
                "Οι λόγοι που προκάλεσαν το τραγικό τέλος της Μικρασιατικής εκστρατείας ήταν:"
            )
        }
        val values10 = ContentValues().apply {
            put("correctAns", 1)

            putNull("optionFive")
            put("optionFour", "Δ. Δεν επεδίωκε  φιλικές σχέσεις με την Τουρκία ")
            put("optionOne", "Α. «Μια παραδοσιακή πολιτική»")
            put(
                "optionThree",
                "Γ.  Ακολουθούσε αντίθετη πολιτική από την πολιτική της δύναμης που κυριαρχούσε στην Ανατολική Μεσόγειο"
            )
            put(
                "optionTwo",
                "Β.  Δεν βασιζόταν σε ορθολογική αξιολόγηση των δεδομένων στην εξωτερική πολιτική "
            )
            put("question", "Ο Ιωάννης Μεταξάς ακολούθησε:")
        }
        val values11 = ContentValues().apply {
            put("correctAns", 4)

            putNull("optionFive")
            put("optionFour", "Δ. Όλα τα παραπάνω")
            put("optionOne", "Α. Για να αποφευχθεί η εθνική ταπείνωση και καταισχύνη")
            put(
                "optionThree",
                "Γ. Για να αποφευχθεί η κατάληψη της βόρειας Ελλάδας από την Βουλγαρία"
            )
            put("optionTwo", "Β. Για να αποφευχθεί ένας εμφύλιος πόλεμος")
            put(
                "question",
                "Ο Ι.  Μεταξάς αποφάσισε την είσοδο της Ελλάδας στον Β’ Παγκόσμιο Πόλεμο "
            )
        }
        val values12 = ContentValues().apply {
            put("correctAns", 4)

            putNull("optionFive")
            put("optionFour", "Δ. Της πολιτικής και του κυνισμού των κατακτητών ")
            put("optionOne", "Α. Της διαμάχης μεταξύ αριστερών και δεξιών πολιτικών δυνάμεων")
            put("optionThree", "Γ. Της οργανωμένης ελληνικής νεολαίας που έπληττε λόγω ανεργίας")
            put("optionTwo", "Β. Για να αποφευχθεί ένας εμφύλιος πόλεμος")
            put(
                "question",
                "Η  ελληνική εθνική Αντίσταση  μετά τη λήξη του Β’ Παγκοσμίου Πολέμου ήταν συνέπεια"
            )
        }
        val values13 = ContentValues().apply {
            put("correctAns", 4)

            putNull("optionFive")
            put("optionFour", "Δ. Όλα τα προηγούμενα")
            put("optionOne", "Α. Την Πολιτική του Πολιτικού Χάους")
            put("optionThree", "Γ.  Την Αρχή των Ποσοτικών Αναλογιών")
            put("optionTwo", "Β. Την Πολιτική των Αντιποίνων")
            put("question", "Κατά τη διάρκεια της Κατοχής οι Γερμανοί εφάρμοσαν: ")
        }
        val values14 = ContentValues().apply {
            put("correctAns", 1)
            putNull("optionFive")
            put("optionFour", "Δ. Η ανιδιοτελής αγάπη προς το Ελληνικό Έθνος")
            put("optionOne", "Α. Η προσδοκία ατομικού πλουτισμού ")
            put("optionThree", "Γ. Η προσπάθεια συμφιλίωσης Ελλήνων αριστερών και δεξιών ανταρτών")
            put("optionTwo", "Β. Η προσφορά βοήθειας στους Έλληνες Αντάρτες")
            put("question", "Τα κίνητρα ένταξης των Ελλήνων στα Τάγματα Ασφαλείας ήταν:")
        }
        val values15 = ContentValues().apply {
            put("correctAns", 2)
            putNull("optionFive")
            put("optionFour", "Δ. Συμφιλίωση με τον Βασιλιά που επέστρεψε από το Κάιρο ")
            put("optionOne", "Α. Συμφιλίωση με τις δεξιές δυνάμεις της Χώρας ")
            put(
                "optionThree",
                "Γ. Συνεργασία με τα Βρετανικά στρατεύματα που παρέμειναν  στην Ελλάδα "
            )
            put("optionTwo", "Β. Μερίδιο στη διακυβέρνηση της χώρας")
            put("question", "Μετά τη λήξη της Κατοχής οι δυνάμεις του ΚΚΕ επεδίωξαν")
        }


        val values16 = ContentValues().apply {
            put("question", "The siege of Constantinople began on 6 April 1453 and lasted 3 days.")
            put("optionOne", "Α. True")
            put("optionTwo", "B. False")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns", 2)
        }
        val values17 = ContentValues().apply {
            put("question", "During the Ottoman period, the Demogerons were in charge of")
            put("optionOne", "Α. Criminal judicial cases")
            put("optionTwo", "Β. Civil Judicial Cases")
            put("optionThree", "C.  All judicial cases")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns", 1)
        }
        val values18 = ContentValues().apply {
            put(
                "question",
                "The institution of Greek Orthodox communities during the Ottoman period"
            )
            put(
                "optionOne",
                "Α. did not manage to curb the abuses of the Ottomans and external interventions"
            )
            put("optionTwo", "Β. helped the Greeks to deal with their problems individually")
            put(
                "optionThree",
                "C. cultivated collectivity but did not ensure communication among the enslaved Greeks"
            )
            put(
                "optionFour",
                "D. provided political autonomy and economic development to the enslaved Greeks"
            )
            putNull("optionFive")
            put("correctAns", 4)
        }
        val values19 = ContentValues().apply {
            put("correctAns", 1)
            putNull("optionFive")
            putNull("optionFour")
            put("optionOne", "Α. The Greeks were «captive-of-the-spear slaves»")
            put("optionThree", "C. They had accepted the authority of their overlord ")
            put(
                "optionTwo",
                "Β. They were incorporated into the Ottoman Empire as an organic part of the conquerors' state"
            )
            put("question", "The Greek Revolution was legitimate and legal because:")
        }
        val values20 = ContentValues().apply {
            put(
                "question",
                "The independent Greece of 1832 was as independent as it was allowed by"
            )
            put("optionOne", "Α.  The Patriarchate")
            put("optionTwo", "Β. Its geopolitical position")
            put("optionThree", "C. The Balkan peoples")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns", 2)
        }
        val values21 = ContentValues().apply {
            put("correctAns", 1)
            putNull("optionFive")
            put("optionFour", "D. he imposed severe fiscal measures ")
            put("optionOne", "A. he showed a lack of legitimacy towards them")
            put(
                "optionThree",
                "C. he remained indifferent to the economic and social plight of the Greek people"
            )
            put(
                "optionTwo",
                "B. he rejected their proposals of cooperation for the joint implementation of the irredentist policy"
            )
            put("question", "King Otto was accused by the Great Powers because:")
        }
        val values22 = ContentValues().apply {
            put("correctAns", 1)
            putNull("optionFive")
            putNull("optionFour")
            put(
                "optionOne",
                "Α. King Constantine involved in the conduct of Greece's foreign policy"
            )
            put("optionThree", "C. In no case was the Greek Constitution violated")
            put("optionTwo", "Β. The Greek army officers revolted against King Constantine")
            put(
                "question",
                "During the National Schism the violation of the Greek Constitution took place when::"
            )
        }
        val values23 = ContentValues().apply {
            put("correctAns", 4)
            put("optionFive", "Ε. None of the above")
            put("optionFour", "D. Slaughter, burning, looting of civilian Muslim residents")
            put("optionOne", "Α. Bombing of unfortified Greek villages")
            put("optionThree", "C. Looting of Greek and Jewish shops")
            put("optionTwo", "Β. Burning of women and children in churches")
            put(
                "question",
                "During the campaign in Asia Minor the Greek army committed the following atrocities against the Muslim population:"
            )
        }
        val values24 = ContentValues().apply {
            put("correctAns", 1)
            put("optionFive", "Ε. King Constantine, who sought the conquest of Constantinople")
            put("optionFour", "D. The unprecedented political myopia of the Turkish protagonists")
            put("optionOne", "Α. The structural parameter of the Great Idea")
            put(
                "optionThree",
                "C. The non-adventurist policy of El. Venizelos's non-coercive policy"
            )
            put("optionTwo", "Β. The social interests of the Great Powers")
            put("question", "The tragic end of the Asia Minor campaign is mainly attributed to:")
        }
        val values25 = ContentValues().apply {
            put("correctAns", 1)
            putNull("optionFive")
            put("optionFour", "D. did not seek friendly relations with Turkey ")
            put("optionOne", "Α. followed «a traditional policy»")
            put(
                "optionThree",
                "C.  followed a policy contrary to the policy of the dominant power in the Eastern Mediterranean"
            )
            put(
                "optionTwo",
                "Β.  did not rely on a rational assessment of the facts in foreign policy"
            )
            put("question", "Ioannis Metaxas")
        }
        val values26 = ContentValues().apply {
            put("correctAns", 4)
            putNull("optionFive")
            put("optionFour", "D. For all the above reasons")
            put("optionOne", "Α. to avoid national humiliation and storming")
            put("optionThree", "C. to avoid the occupation of northern Greece by Bulgaria")
            put("optionTwo", "Β. to avoid a civil war")
            put("question", "Ioannis Metaxas decided the entry of Greece into World War II")
        }
        val values27 = ContentValues().apply {
            put("correctAns", 4)
            putNull("optionFive")
            put("optionFour", "D. The politics and cynicism of the conquerors ")
            put("optionOne", "Α. of the conflict between left-wing and right-wing political forces")
            put("optionThree", "C. The organized Greek youth that was suffering from unemployment")
            put("optionTwo", "Β. The oath taken by Metaxas' followers before his death")
            put(
                "question",
                "The Greek National Resistance after the end of World War II was a consequence: "
            )
        }
        val values28 = ContentValues().apply {
            put("correctAns", 4)

            putNull("optionFive")
            put("optionFour", "D. All of the above")
            put("optionOne", "Α. The Policy of Political Chaos")
            put("optionThree", "C.  The Principle of Quantitative Proportions")
            put("optionTwo", "Β. The Policy of Retaliation")
            put("question", "During the Occupation the Germans applied:")
        }
        val values29 = ContentValues().apply {
            put("correctAns", 1)
            putNull("optionFive")
            put("optionFour", "D. The selfless love for the Greek Nation")
            put("optionOne", "Α. The expectation of personal enrichment")
            put(
                "optionThree",
                "C. The attempt to reconcile Greek left-wing and right-wing guerrillas"
            )
            put("optionTwo", "Β. The offer of assistance to the Greek partisans")
            put(
                "question",
                "The motives for the inclusion of Greeks in the Security Battalions were:"
            )
        }
        val values30 = ContentValues().apply {
            put("correctAns", 2)
            putNull("optionFive")
            put("optionFour", "D. reconciliation with the King who returned from Cairo")
            put("optionOne", "Α. reconciliation with the right-wing forces of the country ")
            put("optionThree", "Γ. cooperation with the British troops that remained in Greece ")
            put("optionTwo", "Β. share in the governance of the country")
            put(
                "question",
                "After the end of the Occupation, the forces of the Communist Party of Greece (KKE) sought to"
            )
        }
        val values31 = ContentValues().apply {
            put("correctAns", 1)
            put(
                "explanation",
                "The 15th century is considered a milestone in the history of the West, as it marks the end of the Middle Ages and the beginnings of modernity. The Renaissance, the Reformation, overseas exploration and great discoveries changed the course of Western Europe. These changes led to the weakening of the feudal system and the theocratic character of European society, elements of the Middle Ages. At the end of the Middle Ages, the notion of the nation-state began to emerge, especially after the collapse of the great imperial units of Western Europe, but also following the gradual disintegration of feudalism which eventually resulted in the emergence of a central power, that of the ruler. The emergence of nation-states in the late 15th century is also fueled by the decline of the power of the Church. The notion of the natio-state favored the organization of human communities with new criteria such as prosperity, security, dignity and self-government of people."
            )
            put("optionOne","A. True")
            put("optionTwo", "B. False")
            put(
                "question",
                "The beginning of the modern times of European History is marked by new social, ideological and economic developments that followed the formation of nation-states at the end of the Middle Ages. "
            )
        }
        val values32 = ContentValues().apply {
            put("correctAns", 2)
            put(
                "explanation",
                "Among the great changes of the West is the Renaissance, as a result of the economic development of cities and the new way of organizing society which in turn provoked new spiritual pursuits. The Renaissance began in Italy in the late Middle Ages and spread throughout Europe. More important representatives and at the same time pioneers of this new humanitarian spirit was Dante, Petrarch and Boccaccio. The progress of this era was the basis for the important achievements of science, letters and arts that followed. Renaissance as a cultural movement had a strong influence on the intellectual life of Europe, as the traditional values of medieval world were challenged.  Europe had now acquired a more anthropocentric character."
            )
            put("optionOne","A. True")
            put("optionTwo", "B. False")
            put(
                "question",
                "The Renaissance primarily was a spiritual and artistic movement. Although Renaissance is a milestone of a new era, it’s not related to Humanism and furthermore man was not at the center of interest of this new movement."
            )
        }
        val values33 = ContentValues().apply {
            put("correctAns", 1)
            put(
                "explanation",
                "The Renaissance questioned the theocratic system imposed on the faithful by the Pope who had neglected his spiritual duties due to the excessive increase of his secular power and due to the conflicts with political leaders. Thus a crisis arose within the Roman Catholic Church which sparked religious controversy in Europe. This controversy resulted in the Reformation of the 16th century. The Reformation marked an era of change in the ecclesiastical affairs of Western Christianity, aimed at the consolidation and renewal of the Church which was no longer able to respond to the anxieties of the faithful. The Reformation provoked long and painful conflicts, as the leaders of the Roman Catholic Church tried to prevent the spread of the spirit of the Reformation by taking measures to defend the Catholic Church. The result of these measures was the Counter-Reformation, resulting in the division of Christianity into Orthodoxy, Roman Catholicism and Protestantism."
            )
            put("optionOne","A. True")
            put("optionTwo", "B. False")
            put(
                "question",
                "The Renaissance irreparably shook the religious and spiritual unity of Christian Europe and changed its map. From now Europe on was divided into various sections with different ideological and political orientation."
            )
        }
        val values34 = ContentValues().apply {
            put("correctAns", 1)
            put(
                "explanation",
                "The Enlightenment is the spiritual and ideological movement that was born and matured in France but quickly spread throughout Europe and beyond. It dates from the end of the 17th century and culminates in the outbreak of the French Revolution in 1789. The trend for political, economic and social change, the development of critical thinking and science, the belief in human progress, are some of the most important expressions of the Enlightenment. The essence of the Enlightenment movement lies in the emergence of Right Reason (Logic) as a unique tool for the interpretation and analysis of societies. The Enlightenment challenged the traditional values of God, human existence, the universe, and largely revised or rejected them. This spiritual revolution had its roots in the Renaissance. The exponents of the new spirit, based on Logic, proposed solutions for the regeneration of society with the main and necessary condition being the protection of human dignity and the education of the people. The self-confidence of the ideas of the Enlightenment pushed and encouraged people to critically examine their world and change it, contributing to the manifestation of the French and Industrial Revolution and consequently the emergence of the Modern World."
            )
            put("optionOne","A. True")
            put("optionTwo", "B. False")
            put(
                "question",
                "The Enlightenment had religious, political, social and economic dimensions that catalyzed the formation of modern Europe, while opening a new path of interpretation and analysis of the world and societies: the path of Logic."
            )
        }
        val values35 = ContentValues().apply {
            put("correctAns", 2)
            put(
                "explanation",
                "The French Revolution was a social revolution that was one of the most important moments in the history, not only of France but of the whole of Europe. Organized by the rising bourgeoisie with the central motto Liberté, égalité, fraternité (\"Freedom-Equality-Fraternity\"). The French Revolution abolished the absolute monarchy in France, overthrowing the feudal system and the arbitrariness of the nobles. The causes of the French Revolution were economic, as all taxes were paid from the Third Class, political, since the bourgeois who paid the taxes were excluded from power and decision-making and social, as from the middle of the 18th century the living conditions of all of the Third Class were constantly deteriorating. Furthermore, the Enlightenment which had already created the right atmosphere for social and political reforms, also contributed to the manifestation of the Revolution. The French Revolution is a milestone for all countries and its principles still affect modern societies. It was the only one of the previous or subsequent revolutions on the European continent that had the character of a mass social revolution.  At the same time the French Revolution had a universal character, because its principles’ repercussions provoked uprisings not only in Europe but also abroad."
            )
            put("optionOne","A. True")
            put("optionTwo", "B. False")
            put(
                "question",
                "The French Revolution failed to create a new world, nor did it trigger further  revolutions on the European continent, as it did not have the power to equip them with new ideas and arguments."
            )
        }
        val values36 = ContentValues().apply {
            put("correctAns", 2)
            put(
                "explanation",
                "The world economy in the 19th century was formed mainly by the British Industrial Revolution that began at the end of the last century (1760-1770) and is considered a milestone in the course of humanity. The main features of the industrialization of production were the extensive use of new techniques and means (mainly the locomotive), the reduction of manual labour, the increase of production, the utilization of new forms of energy (mainly coal), the high growth rates and the concentration of workers in factories. Industrialization has not affected all European countries to the same degree, nor at the same pace. Until the middle of the 19th century it was limited to Great Britain, Northern and Eastern France, Belgium and in some areas on the banks of the Rhine and Northern Italy whilst it was also spread to other parts of Europe and the USA. The result of the Industrial Revolution was the economic growth, surplus capital and the consequent investment needs, the emergence of new social classes, while it caused an imbalance power between the countries of Europe as well as between Europe and the rest of the world."
            )
            put("optionOne","A. True")
            put("optionTwo", "B. False")
            put(
                "question",
                "The Industrial Revolution developed and spread simultaneously to all European countries, causing the same rate of increase in population and life expectancy of its inhabitants, as it maintained the traditional forms of production and energy."
            )
        }
        val values37 = ContentValues().apply {
            put("correctAns", 2)
            put(
                "explanation",
                "Through the developments of the Industrial Revolution, a new social group emerged, the workers, who made industrial products, but who lived in miserable conditions. At the same time, the new way of economy's organization  (as a result of the Industrial Revolution) promoted an economic system known as the \"free market economy\" or capitalism, which allowed entrepreneurs to do whatever they saw necessary to make a profit. Thus individual interest was considered to be more important than social interest. In this context and in combination with the miserable living conditions, the exterminating and long hours of work, the workers were initially pushed to revolt and protest spontaneously, while later they formed trade unions, claiming satisfaction of their demands. The first trade unions that appeared in Britain in 1820 were not legal.  The workers’ employers as well as the European states' governments reacted profoundly. However, eventually they were forced to acknowledge the trade unions. From 1840 onward the governments of the industrialized states took the first measures to improve working conditions.  At the same time intense social problems gave birth to a series of theories known as socialism which emphasized the priority of social interest over the individual interest. The socialist movement aimed to completely replace the capitalist system."
            )
            put("optionOne","A. True")
            put("optionTwo", "B. False")
            put(
                "question",
                "The labour movement developed in response of industrial capitalism aiming at empowering workers and defending their interests."
            )
        }
        val values38 = ContentValues().apply {
            put("correctAns", 1)
            put(
                "explanation",
                "In November 1799, after a coup, Napoleon was proclaimed Viceroy of the French Republic, while in 1804 he proclaimed himself Emperor of France. From 1805 to 1815 a series of victorious campaigns allowed the emperor to defeat all the great powers of Europe and impose his will on them. He caused enormous damage in European countries and millions of deaths as a results endless campaigns. He crushed the armies of the Germans, the Austrians, the Russians and their allies. Only the English could not be defeated. For the French he was the person who put an end to the anarchy of post-revolutionary France, organized public finances, founded the Bank of France and settled the public administration by issuing the Napoleonic Civil Code. He restructured education and inspired the young French to become France's proud citizens and soldiers of the nation. In 1805 he created the Kingdom of Italy and was crowned king, while in 1806 he began to organize the German space by founding the Rhine Federation. He modernized the countries in his sphere of influence, establishing political equality, religious freedom, the abolition of feudal practices and the development of modern forms of government. Napoleon's campaigns in Europe were the driving force behind Poland's independence and the unification of Italy and Germany."
            )
            put("optionOne","A. True")
            put("optionTwo", "B. False")
            put(
                "question",
                "Napoleon was an adventurous and ruthless man. However he is a figure that ranks among the rising stars of human history, and is considered  to be a strategic and governmental genius as well as the founder of European kingdoms and countries, in which he left a deep imprint of his personality."
            )
        }
        val values39 = ContentValues().apply {
            put("correctAns", 2)
            put(
                "explanation",
                "Subsequent to the Congress of Vienna, the political status of the absolute monarchy reinstated in many European countries. Throughout Europe, however, various social groups demanded a constitution, equality, more privileges and national self-determination. These demands led to several revolutions in 1820, 1830 and 1848. Mostly in 1848 peoples and nations revolted in many European states and threatened the political and social status. Europe's prolonged economic, social and political crisis resulted in the revolutionary wave of 1848. However, not all revolutionaries chased the same goals. For example the French revolutionaries sought political freedom and better living conditions while in the Italian peninsula and the German states the revolutionaries pursued fervently the foundation of their own nation-state. Although national movements emerged in the German and Italian territories calling for a  unified liberal state, the peoples' efforts failed. Nevertheless, the revolutions of 1848, known as the \"Spring of Nations\" or the \"Springtime of the Peoples\", brought significant changes to European political reality, severely shaking the old order that had been restored with the Congress of Vienna."
            )
            put("optionOne","A. True")
            put("optionTwo", "B. False")
            put(
                "question",
                "The revolutions that took place in Europe from 1820 to 1848 marked the beginning of a new era.  One of the main reasons for the failure of the revolutionary movements of 1848 was the absolute coherence and identification of goals and perspectives of the revolutionaries which eventually  turned them into sluggish claimants of their national demands."
            )
        }
        val values40 = ContentValues().apply {
            put("correctAns", 1)
            put(
                "explanation",
                "For most of the 19th century there were many different states in the Italian Peninsula. Of these states the only ruled by an Italian monarch was the kingdom of Piedmont and Sardinia, on which the unification of the Italian states was largely based. In 1859-1860 areas of northern Italy were annexed by Piedmont. At the same time in southern Italy a revolution was declared aiming at uniting these areas with Piedmont as well. Thus in 1861 the unified kingdom of Italy was eventually formed. By 1870 the new Italian state was consolidated. On the other hand, in the 19th century two powerful states Austria and Prussia as well as many smaller states coexisted in the German territory. Bismarck, the prime minister (chancellor) of Prussia, sought to accelerate the unification of Germany. Therefore he engaged his country in a confrontation with Austria. In 1866 the Prussian troops defeated the Austrians, founding thus the North German Confederation dominated by Prussia. At the same time all other small independent states in the German territory agreed that in the event of war their armies would be ruled by the King of Prussia. In 1870 Bismarck provoked once again a war with France this time in which all Germans fought for their national unity. In 1871 the German rulers proclaimed the King of Prussia emperor of Germany, which led to the creation of an independent German state."
            )
            put("optionOne","A. True")
            put("optionTwo", "B. False")
            put(
                "question",
                "Many European nation-states -as they are formed today- is the result of a long processes that took place during the 19th century. Their starting point could be detected in the legacy of the French Revolution. Nevertheless, many nation-states have been the outcome of wars, uprisings, negotiations, ideological fermentation and of course time."
            )
        }
        val values41 = ContentValues().apply {
            put("correctAns", 1)
            put(
                "explanation",
                "The term colonialism usually refers to the period 1870-1914 when the overseas expansion of the European states took place, as well as the expansion of the USA hegemony and to a lesser degree that of Japan. However, even before 1870 there had been a certain colonization of areas. For example, in the 16th century Europeans had established colonies in key parts of the world. However, in the 19th century the new form of colonialism included conquest operations, fierce colonial competition, wars and economic exploitation. In fact, in the 1890s, the term \"imperium\" (imperium, Latin: power) began to be widely used to express the colonial penetration of powerful powers. In 1914 the 80% of the world's countries was under the administrative, economic, political and cultural control of Europeans. The latter considered themselves superior to others and therefore they aspired to transmit the European morals, ideas, culture, institutions, technological achievements, the principles of the Christian religions etc. everywhere in the word. Moreover, they tried to exploit raw materials of the colonized regions, precious metals and stones and even to import food from the colonies back to Europe, while at the same time they tried to channel European industrial products to the colonies' markets. Additionally many Europeans settled in these colonies trying to gain economic power and prestige. The wealth of the colonies was plundered whilst the indigenous people were treated as if they were inferior and almost turned into slaves whilst their cultures were devaluated. In fact Europeans drained off the colonial territories and therefore the natives in many cases vigorously reacted and even revolted. Simultaneously competition amongst the colonialists themselves intensified. \r\nThe end of World War I marks the beginning of the decline of colonial regimes. Mohandas K. Gandhi (Mohandas K. Gandhi, 1869-1948) was indeed the symbol of the struggle against the colonialists. After World War II, the colonial empires began to disintegrate and many colonial states gained their independence. Sadly the newly formed countries were unable to organize an even political and economic life. The reasons for decolonization were military, economic political and ideological. The nationalist movements which emerged in the colonial countries cost the European states lives as well as money in order to maintain their armies. Many European governments became reluctant to jeopardize their own countries’ political stability."
            )
            put("optionOne","A. True")
            put("optionTwo", "B. False")
            put(
                "question",
                "Colonialism was an important aspect of the powerful countries' state policy aiming at increasing their authority and virtue through territorial conquest, economic exploitation and cultural domination. The Europeans took the initiative in fragmenting and distributing the whole word among them leading the colonial countries into irreparable misery."
            )
        }
        val values42 = ContentValues().apply {
            put("correctAns", 1)
            put(
                "explanation",
                "World War I, also known as the Great War (French: Grande Guerre), as it was called before the outbreak of World War II, was a general clash of European Powers that lasted from July 1914 until 11 November 1918. Although it was a major intra-European conflict with the main fronts of the war in the Old Continent, the expansion of military operations beyond European borders, the active participation of colonial troops, and the involvement of American forces turned this war into a global one.\r\nThe defeat of the Central Powers called the Triple Alliance (i.e Germany, Austria-Hungary, Ottoman Empire and Bulgaria) by the Allied Powers, also called the Entente Powers (mainly Great Britain, France, from 1915 Italy, Russia till the beginning of 1918 and the USA from 1917 onward), on the one hand led to the collapse of four great empires and the radical changes in the map of Europe, and on the other to  the great Russian Revolution, and eventually to the foundation of the League of Nations. The causes of the war must be sought in the economic conditions of the time and the expansionist aspirations of various states, which resulted in a huge competition between them. At the same time, the French policy of \"revenge\", i.e. the desire of France to restore its prestige and regain Alsace and Lorraine (both lost in the Franco-German war of 1870 - 1871) triggered tension between France and Germany. Simultaneously Austria-Hungary was competitive towards Russia due to sovereignty in the Balkans. Russia, on the other hand, attempted to establish a route tο the Mediterranean Sea, supported the Pan-Slavic movement, and considered itself a natural protector of the Orthodox peoples of the Balkans. Naturally, Germany and Austria-Hungary opposed vigorously to Russia's aspirations.\r\nAt the end of the war nearly ten million soldiers were dead as a result of the regrettable hostilities that took placed. This number far exceeds the total number of soldiers who died in the wars of the last hundred years."
            )
            put("optionOne","A. True")
            put("optionTwo", "B. False")
            put(
                "question",
                "World War I was one of the most devastating wars in modern history. It was a horrific tragedy for humanity, a conflict incomparable to any previous one, both in terms of the number of people involved and the cost of money and human lives. The catalysts for the outbreak of World War I were imperialism, nationalism and militarism."
            )
        }
        val values43 = ContentValues().apply {
            put("correctAns", 2)
            put(
                "explanation",
                "The social and economic turmoil that followed World War I severely destabilized the fledgling German republic as it was severely treated by the victors of the war; Germany lost all its colonies, was forced to disband its army almost completely and pay huge sums of money in means of reparation to the European countries. Germany was brought to its knees; foreign military forces would now be stationed inside the country, on its western border, to prevent a new invasion of Belgium or France. As a culmination to all these, Germany was forced to take full and exclusive moral and political responsibility for instigating the war (and therefore for all the deaths and disasters that followed) thus accepting a stigma before all of humanity. This humiliating attitude of the allies towards the defeated Germany naturally angered many Germans and created the conditions for Nazi propaganda to take root 15 years later, which, among other things, promised to punish Germany's enemies and give back to the German people its lost dignity. "
            )
            put("optionOne","A. True")
            put("optionTwo", "B. False")
            put(
                "question",
                "Following the devastation caused by World War I, the victorious Western Powers imposed a series of harsh conditions on the defeated nations. These conditions deprived the Central Powers (Germany, Austria-Hungary and later Ottoman Turkey and Bulgaria) of important territories. However the winners did not impose war reparations on the defeated, and thus the Germans considered their country especially favoured."
            )
        }
        val values44 = ContentValues().apply {
            put("correctAns", 2)
            put(
                "explanation",
                "The League of Nations (abbreviated as LON) was an International Organization established in 1920- immediately after the First World War- in Paris. It was founded on the initiative of the United States aiming at reconciling all states involved in the war. LON’s main principle was to maintain world peace and settle international disputes through negotiation. The League of Nations was a mechanism-institution aiming at promoting international cooperation whilst each member- state had the right to remain sovereign in regulating its internal affairs. Furthermore, all participant countries were equally represented in LON’s General Assembly. Member countries pledged to exchange information on armaments programs, to make the best efforts to improve working conditions in their countries, as well as to work together to control disease and slavery measures etc.\r\n Unfortunately the outbreak of World War II proved that the League had failed in its primary mission. After the end of World War II, the United Nations (UN) replaced the League of Nations, which was officially abolished in 1946."
            )
            put("optionOne","A. True")
            put("optionTwo", "B. False")
            put(
                "question",
                "The institution of the League of Nations intended to promote peace and security for its citizens. However the organisation abolished self-reliance and barred member-states from settling their own internal affairs, thus circumventing their independence, whilst also promoted globalization."
            )
        }
        val values45 = ContentValues().apply {
            put("correctAns", 2)
            put(
                "explanation",
                "The devastating war reparations imposed after World War I, combined with a generalized period of inflation rates in Europe in the 1920s - yet another direct impact of the catastrophic Word War I - led to a gradual rise of hyperinflation in German's economy. This hyper-inflationary period, combined with the effects of the Great Recession (which began in 1929) significantly undermined the stability of the German economy, depleting the personal savings of the middle class and causing mass unemployment\\r\\nThe hardships caused by the social and economic unrest in the aftermath of World War I, the burdensome conditions of peace forced by the winners, the efforts of Western European powers to marginalize Germany, and the undue fear of the German middle class to a possible communist \\\"invasion\\\",  led to the formation of many far-right political parties in Germany. The same factors turned the German people into a more authoritarian political direction, a form of leadership that the German electorate eventually found in Adolf Hitler and his National Socialist Party. Similar conditions also benefited right-wing authoritarian regimes in Eastern Europe, ultimately leading to violent anti-Semitism and discrimination against ethnic minorities throughout the region."
            )
            put("optionOne","A. True")
            put("optionTwo", "B. False")
            put(
                "question",
                "The economic difficulties faced by the Germans after World War I, the social discontent, the mass unemployment, the moral and national humiliation of their country by the victors of the war, turned the lower and middle classes against Hitler's authoritarianism and dictatorship, thus reinforcing  the prevalence of leftist ideology and the rise of communism."
            )
        }
        val values46 = ContentValues().apply {
            put("correctAns", 1)
            put(
                "explanation",
                "After the World War I, the industrial production and the average income rapidly doubled in the US. The New York Stock Exchange was constantly rising, but when, in October 1929, some large investors began to shell their shares, a severe financial problem arose which led to the famous crash (= bankruptcy). By 1931, thousands of businesses had closed and thousands of people had lost their jobs. The crisis spread to Europe as well, as American banks withdrew the funds they had lent to European countries. The economic crisis was followed by a rapid decline in industrial and agricultural production, employment and trade. The effects of the economic crisis significantly upset the whole world. The magnitude and multidimensional nature of the economic crisis brought about various consequences and effects on European society as well as Europe’s political system. The great crisis ended at a different time for each country. Most countries tried to implement certain relief programs.  However, their political life went through turmoil, and, even worse, in some countries desperate citizens turned to demagogic nationalists, such as Adolf Hitler. The middle bourgeoisie, with the bankruptcy of their businesses, lost their economic status and became members of the proletariat. Thus, a social crisis arose which eventually was transformed into an ideological one. In Germany and Italy, due to the weakness of the old political system, the economic crisis and the unemployment, extreme ideologies emerged and soon diffused through societies. Nazism led by Adolf Hitler and fascism led  Benito Mussolini, who both seized power in Germany and Italy alike, became very fond amongst the people and promised to transform their countries into a superpower."
            )
            put("optionOne","A. True")
            put("optionTwo", "B. False")
            put(
                "question",
                "After the economic crisis of 1929, most European countries were unable to deal with their enormous economic catastrophe, which damaged their international prestige, and also caused internal social tensions and forced their citizens to embrace extreme ideologies such as fascism and Nazism."
            )
        }
        val values47 = ContentValues().apply {
            put("correctAns", 2)
            put(
                "explanation",
                "World War II is the largest war and the one that had the highest death toll - mostly civilians - in history. To date, it is believed that one of the main causes of the World War II - if not the most crucial - was the way World War I ended. It lasted a total of 6 years and 1 day (September 1, 1939 to September 2, 1945). Conducted almost anywhere in the world (Europe, Pacific, Atlantic, South East Asia, China, Middle East, Mediterranean, North Africa, Horn of Africa, Australia), World War II is often described as a \"total war\" in which millions of people lost their lives in mass executions, deportations and concentration camps or even died due to starvation, forced labour and bombing. Ruined cities, devastated economies, deep feelings of horror and despair were some of the consequences of the war, whilst for the first time in history new weapons of mass destruction were used (among them the atomic bomb). In 1945, when the war ended, a period of reorganization followed for the whole word. However, sadly, a new division began, known as the \"Cold War,\" which brought the United States and the USSR face to face, with rivalry once again affecting the world."
            )
            put("optionOne","A. True")
            put("optionTwo", "B. False")
            put(
                "question",
                "Europe's weakening international role and position, which had begun with World War I, deteriorated and eventually  sealed after the events of World War II. The ruined Europe of 1945 was now the subject of rivalry between the two new superpowers, the United States and the Soviet Union."
            )
        }
        val values48 = ContentValues().apply {
            put("correctAns", 2)
            put(
                "explanation",
                "All countries conquered by the Axis powers during the World War II were severely tested whilst the conquered populations suffered from deprivation, looting, oppression and violence. Millions of people in Eastern Europe were particularly hard hit. By 1945, the Germans and their collaborators had killed about two out of three European Jews as part of the \"Final Solution\". The \"Final Solution\" was the Nazi policy of exterminating the Jews who had been transferred from the conquered countries to death camps. The same fate befell many prisoners of war from Eastern European countries, and other Europeans whom the Nazis considered \"subhuman\". The Nazis believed that the Aryan Germans were a biologically superior race, destined to subjugate Europe. Under the Nazi regime, millions of people were murdered through systematic social and ethnic cleansing. The German Nazi authorities, in addition to the Jews, turned against other \"racially / biologically inferior\" population groups because of their political views, ideology and sexual preferences. From the early years of the Nazi regime those deemed socially unacceptable were persecuted. Among them were Roma (Gypsies), people with disabilities, Polish and Soviet citizens, communists, socialists, Jehovah's Witnesses and homosexuals. The majority of these people died from confinement and hardship."
            )
            put("optionOne","A. True")
            put("optionTwo", "B. False")
            put(
                "question",
                "The Holocaust was an impulsive state policy of persecution and extermination by the Nazi regime and its collaborators. During the Holocaust, the German authorities for revenge and retaliation against their opponents targeted and exterminated population groups due to their alleged racial and biological inferiority, but also for political, ideological and behavioral reasons."
            )
        }
        val values49 = ContentValues().apply {
            put("correctAns", 2)
            put(
                "explanation",
                "The brutality of the war revived the idea of creating an international organization that would settle differences between states by preventing new conflicts. In this context, in 1945 an international organization known as the United Nations (UN) was established with the participation of fifty-one states. All nations were to be represented in the plenary of the United Nations, but there was to be a smaller decision-making body, the Security Council, which consisted of 11 members initially and 17 later. Certain of these members were permanent (England, France, USA, China, and Soviet Union). These five countries were given the right to have the first say (dominant voice) in all decisions. However, power over major issues was given to the Security Council, but still no decision could be taken without the consent of the five permanent members of the Council. \r\nSome of the UN goals were: the preservation of peace, the protection of human rights, the guarantee of equal rights for all peoples, the care of refugees, the protection of the environment. The UN, however, became an early battleground between the powers, especially the United States and the Soviet Union. Although in some cases the UN achieved its goals, in certain other cases proved to be incapable of enforcing international law. The work of the United Nations in providing humanitarian aid and in rescuing cultural heritage has been and also continues to be important in our days."
            )
            put("optionOne","A. True")
            put("optionTwo", "B. False")
            put(
                "question",
                "The UN succeeded the ineffective League of Nations aiming at preserving world peace and security as well as to establish friendly relations between nations. An additional goal of the UN was the exemplary punishment of the Axis powers that caused humanity so many sufferings during World War II."
            )
        }
        val values50 = ContentValues().apply {
            put("correctAns", 1)
            put(
                "explanation",
                "NATO is a military defense alliance of Western countries aiming at developing cooperation between member-countries in various fields (military, political, economic, social and educational), promoting at the same time geopolitical interests and preventing an armed attack against a member state. This alliance was signed in April 1949 in Washington by 12 European and North American countries (Belgium, Great Britain, France, Denmark, USA, Iceland, Italy, Canada, Luxembourg, Norway, Netherlands, Portugal). Today, NATO has 30 member states. They all decide on security issues in various areas based on democratic values and peacefully settle any disputes. \r\nThe European Economic Community (EEC), as the European Community was originally called, was founded on 25 March 1957 with the aim of establishing a Common Market with open borders between its members, allowing free transport of goods, persons, services and capital.  When in 1993 (Treaty of Maastricht) the European Union was founded, the EEC was renamed to European Community, and became one of the three pillars of the European Union. Eventually, in 2009 (Treaty of Lisbon) the European Community was fully absorbed by  theEuropean Union.\r\nInitially, in 1993, the European Union had 12 members with a common defense program and military policy as well as uniformity in matters of justice, asylum, free transportation within the Union, a common policy on industry, consumption and environmental protection, in accordance with the principles of the Treaty Maastricht. Since then, new amending treaties have extended European Union’s powers and gradually the number of its member states have been increased. The European Union currently has 27 members and is considered  to be the strongest union of states to date in world history, with economic, political, social and cultural aspirations."
            )
            put("optionOne","A. True")
            put("optionTwo", "B. False")
            put(
                "question",
                "In the aftermath of the devastation of World War II, the peoples of Europe sought internal reconstruction and development for their countries not through competition and conquest but through political, economic and military cooperation. In our day the institutionalization of the rights and obligations of European citizens creates a common European identity which respects diversity and multiculturalism."
            )
        }
        val values51 = ContentValues().apply {
            put("correctAns", 1)
            put(
                "explanations",
                "Ο 15ος αιώνας θεωρείται ορόσημο για την ιστορία της Δύσης, αφού σηματοδοτεί το τέλος του Μεσαίωνα και τις απαρχές της νεωτερικότητας. Η Αναγέννηση, η Μεταρρύθμιση, οι υπερπόντιες εξερευνήσεις και οι μεγάλες ανακαλύψεις άλλαξαν την πορεία της Δυτικής Ευρώπης. Οι αλλαγές αυτές έγιναν η αιτία να εξασθενίσει το φεουδαλικό σύστημα και ο θεοκρατικός χαρακτήρας της κοινωνίας της Ευρώπης, στοιχεία κατ΄ εξοχήν των Μέσων Χρόνων.\r\nΣτα τέλη το Μεσαίωνα αρχίζει να αναδύεται η αντίληψη του έθνους- κράτους, κυρίως μετά την κατάρρευση των μεγάλων αυτοκρατορικών συνόλων της Δυτικής Ευρώπης, αλλά και την σταδιακή αποδόμηση της φεουδαρχίας που είχαν σαν αποτέλεσμα την ανάδυση μιας κεντρικής εξουσίας, αυτής του ηγεμόνα. Η εμφάνιση των εθνών-κρατών στα τέλη του 15ου αιώνα εφορμάται επίσης από την παρακμή της δύναμης της Εκκλησίας, που ευνόησε την οργάνωση των ανθρώπινων κοινοτήτων με νέα κριτήρια, όπως η ευημερία, η ασφάλεια, η αξιοπρέπεια και η αυτοδιοίκηση των ανθρώπων ως ατόμων ανεξάρτητων."
            )
            put("optionOne", "Α. ΣΩΣΤΟ")
            put("optionTwo", "Β. ΛΑΘΟΣ")
            put(
                "question",
                "Η απαρχή των νεότερων χρόνων της Ευρωπαϊκής Ιστορίας σηματοδοτείται από νέες κοινωνικές, ιδεολογικές και οικονομικές εξελίξεις που ακολούθησαν τη διαμόρφωση των εθνικών κρατών στα τέλη του Μεσαίωνα. "
            )
        }
        val values52 = ContentValues().apply {
            put("correctAns", 2)
            put(
                "explanations",
                "Ανάμεσα στις μεγάλες αλλαγές της Δύσης συγκαταλέγεται η Αναγέννηση, ως αποτέλεσμα της οικονομικής ανάπτυξης των πόλεων και του νέου τρόπου οργάνωσης της κοινωνίας που προκάλεσαν με τη σειρά τους νέες πνευματικές αναζητήσεις. Η Αναγέννηση ξεκίνησε στην Ιταλία κατά τον ύστερο Μεσαίωνα  και εξαπλώθηκε σε όλη την Ευρώπη με κύριους εκπροσώπους και πρωτεργάτες του νέου αυτού ανθρωπιστικού πνεύματος τον Δάντη, τον Πετράρχη και τον Βοκάκιο. \nΗ πρόοδος αυτής της εποχής αποτέλεσε τη βάση για τα σημαντικά επιτεύγματα της επιστήμης, των γραμμάτων και των τεχνών που ακολούθησαν, ενώ ως πολιτιστικό κίνημα άσκησε έντονη επίδραση στην πνευματική ζωή της Ευρώπης, αφού αμφισβητήθηκαν οι παραδοσιακές αξίες του μεσαιωνικού κόσμου, οι οποίες απέκτησαν πλέον περισσότερο ανθρωποκεντρικό χαρακτήρα."
            )
            put("optionOne", "Α. ΣΩΣΤΟ")
            put("optionTwo", "Β. ΛΑΘΟΣ")
            put(
                "question",
                "Η Αναγέννηση ως κατεξοχήν πνευματικό και καλλιτεχνικό κίνημα σχετίζεται με τον Ουμανισμό χωρίς να θέτει τον άνθρωπο στο κέντρο του ενδιαφέροντος ενώ ταυτόχρονα αποτελεί ορόσημο μιας νέας εποχής."
            )
        }
        val values53 = ContentValues().apply {
            put("correctAns", 1)
            put(
                "explanations",
                "Η Αναγέννηση έθεσε σε αμφισβήτηση το θεοκρατικό σύστημα που είχε επιβάλει ο Πάπας στους πιστούς,  ο οποίος είχε απομακρυνθεί από τα πνευματικά του καθήκοντα λόγω της υπερβολικής αύξησης της κοσμικής του εξουσίας και της σύγκρουσής του με τους πολιτικούς άρχοντες.\r\nΈτσι επήλθε κρίση στους κόλπους της Ρωμαιοκαθολικής Εκκλησίας που πυροδότησε θρησκευτικές διαμάχες στην Ευρώπη που είχαν ως αποτέλεσμα τη Μεταρρύθμιση του 16ου αιώνα που με τη σειρά της σηματοδότησε την εποχή των αλλαγών στα εκκλησιαστικά ζητήματα της δυτικής χριστιανοσύνης, και είχε στόχο την εξυγίανση και ανανέωση της Εκκλησίας, η οποία πλέον αδυνατούσε να ανταποκριθεί στις ανησυχίες των πιστών.\r\nΗ Μεταρρύθμιση προκάλεσε μακροχρόνιες και οδυνηρές συγκρούσεις , καθώς οι ιθύνοντες της Ρωμαιοκαθολικής εκκλησίας προσπάθησαν να εμποδίσουν την εξάπλωση του πνεύματος της Μεταρρύθμισης λαμβάνοντας μέτρα για την υπεράσπιση της Καθολικής Εκκλησίας. Αποτέλεσμα των μέτρων αυτών ήταν η Αντιμεταρρύθμιση, με αποτέλεσμα τη διαίρεση του χριστιανισμού στην Ορθοδοξία, τον Ρωμαιοκαθολικισμό και τον Προτεσταντισμό (διαμαρτυρόμενοι)"
            )
            put("optionOne", "Α. ΣΩΣΤΟ")
            put("optionTwo", "Β. ΛΑΘΟΣ")
            put(
                "question",
                "Η Αναγέννηση κλόνισε ανεπανόρθωτα την θρησκευτική και πνευματική ενότητα της χριστιανικής Ευρώπης και την αλλαγή του χάρτη της αφού χωρίστηκε σε τμήματα με διαφορετικό ιδεολογικό και πολιτικό προσανατολισμό."
            )
        }
        val values54 = ContentValues().apply {
            put("correctAns", 1)
            put(
                "explanations",
                "Ο Διαφωτισμός είναι το πνευματικό και ιδεολογικό κίνημα που γεννήθηκε και ωρίμασε στη Γαλλία αλλά γρήγορα εξαπλώθηκε σε ολόκληρη την Ευρώπη και έξω από αυτήν.  Εκτείνεται χρονικά από τα τέλη του 17ου αιώνα και κορυφώνεται στο ξέσπασμα της Γαλλικής Επανάστασης το 1789. \r\nΗ τάση για πολιτικές, οικονομικές και κοινωνικές μεταβολές, η ανάπτυξη της κριτικής σκέψης και της επιστήμης, η πίστη στην πρόοδο του ανθρώπου, αποτελούν μερικές από τις πιο σημαντικές εκφράσεις του Διαφωτισμού. Η ουσία του κινήματος του Διαφωτισμού έγκειται στην ανάδειξη του Ορθού Λόγου (Λογικής) σε μοναδικό εργαλείο ερμηνείας και ανάλυσης των κοινωνιών\r\nΟ Διαφωτισμός αμφισβήτησε τις παραδοσιακές αξίες που αφορούσαν τον Θεό, την ανθρώπινη ύπαρξη, το σύμπαν και σε μεγάλο βαθμό τις αναθεώρησε ή τις απέρριψε ριζικά. Αυτή η πνευματική επανάσταση είχε τις ρίζες της στην Αναγέννηση. Οι εκφραστές του νέου πνεύματος βασιζόμενοι στη Λογική, πρότειναν λύσεις για την ανάπλαση της κοινωνίας με κύρια και αναγκαία προϋπόθεση την προστασία της αξιοπρέπειας του ανθρώπου και την παιδεία του λαού. \r\nΗ αυτοπεποίθηση των ιδεών του Διαφωτισμού έσπρωξε και ενθάρρυνε τους ανθρώπους να εξετάσουν κριτικά τον κόσμο τους και να τον αλλάξουν συντελώντας στην εκδήλωση της Γαλλικής και Βιομηχανικής Επανάστασης και κατά συνέπεια την εμφάνιση του Σύγχρονου Κόσμου."
            )
            put("optionOne", "Α. ΣΩΣΤΟ")
            put("optionTwo", "Β. ΛΑΘΟΣ")
            put(
                "question",
                "Η κίνηση του Διαφωτισμού είχε θρησκευτικές, πολιτικές, κοινωνικές και οικονομικές  διαστάσεις που επέδρασσαν καταλυτικά στη διαμόρφωση της σύγχρονης Ευρώπης, ενώ άνοιξε ένα νέο δρόμο ερμηνείας και ανάλυσης του κόσμου και των κοινωνιών: το δρόμο της Λογικής."
            )
        }
        val values55 = ContentValues().apply {
            put("correctAns", 2)
            put(
                "explanations",
                "Η Γαλλική Επανάσταση ήταν μια κοινωνική επανάσταση που αποτέλεσε μια από τις πιο σημαντικές στιγμές στην ιστορία, όχι μόνο της Γαλλίας αλλά και ολόκληρης της Ευρώπης. Οργανώθηκε από την ανερχόμενη αστική τάξη με κεντρικό σύνθημα το τρίπτυχο «Ελευθερία-Ισότητα-Αδελφότητα», κατήργησε την απόλυτη μοναρχία στη Γαλλία γκρεμίζοντας το φεουδαρχικό σύστημα και τις αυθαιρεσίες των ευγενών.\r\nΤα αίτια της Γαλλικής Επανάστασης ήταν οικονομικά, καθώς το σύνολο των φόρων πληρωνόταν από την Τρίτη Τάξη, πολιτικά, αφού οι αστοί που πλήρωναν τους φόρους είχαν αποκλειστεί από την εξουσία και τη λήψη αποφάσεων και κοινωνικά γιατί από τα μέσα του 18ου αιώνα οι συνθήκες ζωής όλης της Τρίτης Τάξης επιδεινώνονταν διαρκώς. Στην εκδήλωση της Επανάστασης συνέβαλε και το κίνημα του Διαφωτισμού που είχε δημιουργήσει το κατάλληλο κλίμα για κοινωνικές και πολιτικές μεταρρυθμίσεις. \r\nΗ Γαλλική Επανάσταση αποτελεί ορόσημο για όλες τις χώρες ενώ οι αρχές της αποτελούν ακόμη και σήμερα σημείο αναφοράς. Ήταν η μόνη από τις προηγούμενες ή και τις επόμενες επαναστάσεις της ευρωπαϊκής ηπείρου που είχε χαρακτήρα μαζικής κοινωνικής επανάστασης  και  ταυτόχρονα οικουμενικό χαρακτήρα, καθώς η απήχηση των ιδεών της προκάλεσε εξεγέρσεις όχι μόνο στην Ευρώπη αλλά και έξω από αυτήν."
            )
            put("optionOne", "Α. ΣΩΣΤΟ")
            put("optionTwo", "Β. ΛΑΘΟΣ")
            put(
                "question",
                "Η Γαλλική Επανάσταση δεν κατάφερε να δημιουργήσει ένα νέο κόσμο, ούτε έδωσε το έναυσμα για τις επόμενες επαναστάσεις της Ευρωπαϊκής ηπείρου, αφού ατυχώς δεν τις εξόπλισε με ιδέες και επιχειρήματα."
            )
        }
        val values56 = ContentValues().apply {
            put("correctAns", 2)
            put(
                "explanations",
                "Η οικονομία του κόσμου τον 19ο αιώνα διαμορφώθηκε κυρίως από τη Βρετανική Βιομηχανική Επανάσταση που ξεκίνησε στα τέλη του προηγούμενου αιώνα (1760-1770) και θεωρείται σταθμός για την πορεία της ανθρωπότητας. Τα κύρια γνωρίσματα της εκβιομηχάνισης της παραγωγής ήταν η εκτεταμένη χρήση νέων τεχνικών και μέσων, (κυρίως της ατμομηχανής), ο περιορισμός της χειρωνακτικής εργασίας, η αύξηση της παραγωγής, η αξιοποίηση νέων μορφών ενέργειας (κυρίως του άνθρακα), οι υψηλοί ρυθμοί ανάπτυξης και η συγκέντρωση των εργαζομένων στα εργοστάσια. \r\nΗ εκβιομηχάνιση δεν επηρέασε στον ίδιο βαθμό όλες τις χώρες τις Ευρώπης, ούτε με τους ίδιους ρυθμούς. Μέχρι τα μέσα του 19ου αιώνα περιοριζόταν στη Μεγάλη Βρετανία, τη Βόρεια και Ανατολική Γαλλία, το Βέλγιο, σε κάποιες περιοχές στις όχθες του Ρήνου και στη Βόρεια Ιταλία. Στη συνέχεια διαδόθηκε σε νέες περιοχές της Ευρώπης και των Η.Π.Α\r\nΑποτέλεσμα της Βιομηχανικής Επανάστασης ήταν η οικονομική ανάπτυξη, το πλεόνασμα κεφαλαίων και οι συνακόλουθες επενδυτικές ανάγκες, η εμφάνιση νέων κοινωνικών τάξεων και οι αλλαγές στις σχέσεις τους, ενώ προκάλεσε ανισορροπία στο συσχετισμό δυνάμεων τόσο ανάμεσα στις χώρες της Ευρώπης, όσο και στο συσχετισμό δυνάμεων της Ευρώπης και του υπόλοιπου κόσμου."
            )
            put("optionOne", "Α. ΣΩΣΤΟ")
            put("optionTwo", "Β. ΛΑΘΟΣ")
            put(
                "question",
                "Η Βιομηχανική Επανάσταση αναπτύχθηκε και εξαπλώθηκε ταυτόχρονα σε όλες τις Ευρωπαϊκές χώρες προκαλώντας το ίδιο ποσοστό  αύξησης του πληθυσμού και του ορίου ζωής των κατοίκων της, αφού διατήρησε τις παραδοσιακές μορφές παραγωγής και ενέργειας."
            )
        }
        val values57 = ContentValues().apply {
            put("correctAns", 2)
            put(
                "explanations",
                "Μέσα από τις εξελίξεις της Βιομηχανικής Επανάστασης αναδύθηκε μια νέα κοινωνική ομάδα, οι εργάτες, που κατασκεύαζαν τα βιομηχανικά προϊόντα, οι οποίοι όμως διαβιούσαν σε άθλιες συνθήκες.  Ταυτόχρονα ο νέος τρόπος οργάνωσης της οικονομίας, (αποτέλεσμα της Βιομηχανικής Επανάστασης) προώθησε ένα οικονομικό σύστημα, γνωστό ως «οικονομία της ελεύθερης αγοράς» ή κεφαλαιοκρατία ή καπιταλισμός, που επέτρεπε στους επιχειρηματίες να πράττουν ό,τι εκείνοι έκριναν αναγκαίο για να κερδίζουν, με το ατομικό συμφέρον να θεωρείται σημαντικότερο του κοινωνικού.\r\nΣε αυτό το πλαίσιο σε συνδυασμό με τις άθλιες συνθήκες διαβίωσης και την εξοντωτική και πολύωρη εργασία οι εργάτες ωθήθηκαν αρχικά να ξεσηκώνονται και να διαμαρτύρονται αυθόρμητα, ενώ  στη συνέχεια  δημιούργησαν εργατικά συνδικάτα διεκδικώντας οργανωμένα πλέον την ικανοποίηση των αιτημάτων τους. \r\nΤα  πρώτα συνδικάτα των εργατών που εμφανίστηκαν στη Μεγάλη Βρετανία το 1820 δεν ήταν νόμιμα γιατί οι κυβερνήσεις των κρατών και οι εργοδότες τους αντιδρούσαν, ενώ υποχρεώθηκαν να τα αναγνωρίσουν αργότερα. Από το 1840 και μετά οι κυβερνήσεις των βιομηχανικών κρατών πήραν τα πρώτα μέτρα βελτίωσης των συνθηκών εργασίας, ενώ παράλληλα τα έντονα κοινωνικά προβλήματα γέννησαν μια σειρά θεωρίες που επειδή τόνιζαν την προτεραιότητα του κοινωνικού (social) συμφέροντος έναντι του ατομικού έγιναν γνωστές με τον γενικό όρο σοσιαλισμός. Το σοσιαλιστικό κίνημα είχε στόχο να αντικαταστήσει εξ ολοκλήρου το καπιταλιστικό σύστημα."
            )
            put("optionOne", "Α. ΣΩΣΤΟ")
            put("optionTwo", "Β. ΛΑΘΟΣ")
            put(
                "question",
                "Το εργατικό κίνημα αναπτύχθηκε ως απάντηση της ανάπτυξης του βιομηχανικού καπιταλισμού με στόχο είχε την ενδυνάμωση των εργατών και την προάσπιση των συμφερόντων τους και την εξάλειψη του καπιταλιστικού συστήματος."
            )
        }
        val values58 = ContentValues().apply {
            put("correctAns", 1)
            put(
                "explanations",
                "Το Νοέμβριο του 1799 ύστερα από πραξικόπημα ο Ναπολέων ανακηρύχθηκε Πρωθύπατος της Γαλλικής Δημοκρατίας, ενώ το 1804 αυτοανακηρύχθηκε Αυτοκράτορας της Γαλλίας. Από το 1805 ως το 1815 μια σειρά νικηφόρων εκστρατειών επιτρέπει στον αυτοκράτορα να νικήσει όλες τις μεγάλες δυνάμεις τις Ευρώπης και να τους επιβάλλει τη θέλησή του. Προκάλεσε τεράστιες καταστροφές και εκατομμύρια θανάτους από τις ατελείωτες εκστρατείες. Συνέτριψε τους στρατούς των Γερμανών, Αυστριακών, Ρώσων και των συμμάχων τους. Μόνο τους Άγγλους δεν κατάφερε να νικήσει.\r\nΓια του Γάλλους ήταν το πρόσωπο που έδωσε τέλος στην αναρχία της μετεπαναστατικής Γαλλίας, οργάνωσε τα δημόσια οικονομικά, ίδρυσε την Τράπεζα της Γαλλίας και τακτοποίησε την δημόσια διοίκηση εκδίδοντας τον Ναπολεόντειο Αστικό Κώδικα. Αναδιάρθρωσε την εκπαίδευση και ενέπνευσε τους νέους Γάλλους να γίνουν αυριανοί περήφανοι πολίτες και στρατιώτες του έθνους, ενώ έθεσε τις βάσεις για την αποκατάσταση της Ανεξιθρησκείας\r\nΤο 1805 δημιούργησε το Βασίλειο της Ιταλίας και στέφθηκε βασιλιάς του, ενώ το 1806 άρχισε να οργανώνει τον γερμανικό χώρο ιδρύοντας την Ομοσπονδία του Ρήνου. Εκσυγχρόνισε  τις χώρες στη σφαίρα επιρροής του, θεμελιώνοντας την πολιτική ισότητα, τη θρησκευτική ελευθερία την κατάργηση των φεουδαρχικών πρακτικών και την ανάπτυξη νεωτερικών μορφών διοίκησης. Οι εκστρατείες του Ναπολέοντα στην Ευρώπη αποτέλεσαν τον κινητήριο τροχό της ανεξαρτησίας της Πολωνίας και της ενοποίησης της Ιταλίας και της Γερμανίας, ενώ έστρεψε το ενδιαφέρον των Ευρωπαίων ηγετών στην απόκτηση αποικιών για να αποφεύγονται στο μέλλον τόσο αιματηρές αναμετρήσεις στον Ευρωπαϊκό χώρο."
            )
            put("optionOne", "Α. ΣΩΣΤΟ")
            put("optionTwo", "Β. ΛΑΘΟΣ")
            put(
                "question",
                "Ο Ναπολέων υπήρξε τυχοδιώκτης και αδίστακτος, όμως είναι μια προσωπικότητα που κατατάσσεται στους διάττοντες αστέρες της ανθρώπινης ιστορίας, ενώ θεωρείται στρατηγική και κυβερνητική μεγαλοφυΐα καθώς και θεμελιωτής ευρωπαϊκών βασιλείων και χωρών, στις οποίες άφησε βαθιά χαραγμένη τη σφραγίδα της προσωπικότητάς του."
            )
        }
        val values59 = ContentValues().apply {
            put("correctAns", 2)
            put(
                "explanations",
                "Μετά το Συνέδριο της Βιέννης και την ομώνυμη συνθήκη το καθεστώς της απόλυτης μοναρχίας επέστρεψε σε πολλά ευρωπαϊκά κράτη. Σε όλη την Ευρώπη όμως διάφορες κοινωνικές ομάδες ζητούσαν σύνταγμα, ισότητα, προνόμια, περισσότερα προνόμια και εθνική αυτοδιάθεση. Όλα αυτά οδήγησαν σε Επαναστάσεις το 1820, το 1830 και το 1848.\r\nΚυρίως το 1848 οι λαοί και τα έθνη επαναστάτησαν σε πολλά ευρωπαϊκά κράτη και απείλησαν το πολιτικό και κοινωνικό καθεστώς. Το επαναστατικό κύμα του 1848 ήταν απόρροια της παρατεταμένης οικονομικής, κοινωνικής και πολιτικής κρίσης της Ευρώπης. Οι επαναστάτες όμως δεν είχαν όλοι τους ίδιους στόχους, για παράδειγμα οι Γάλλοι επαναστάτες επεδίωκαν πολιτικές ελευθερίες και καλύτερες συνθήκες ζωής ενώ στην ιταλική χερσόνησο και στα γερμανικά κράτη οι επαναστάτες ήθελαν να δημιουργήσουν δικό τους έθνος – κράτος. \r\nΕν τέλει στα γερμανικά και ιταλικά κράτη δημιουργήθηκαν εθνικά κινήματα που ζητούσαν ενιαία φιλελεύθερα κράτη όμως οι προσπάθειές τους απέτυχαν. \r\nΠαρόλα αυτά οι επαναστάσεις του 1848, γνωστές ως «άνοιξη των λαών» έφεραν σημαντικές αλλαγές στην ευρωπαϊκή πολιτική πραγματικότητα κλονίζοντας έντονα την παλαιά τάξη πραγμάτων που είχε αποκατασταθεί με το Συνέδριο της Βιέννης."
            )
            put("optionOne", "Α. ΣΩΣΤΟ")
            put("optionTwo", "Β. ΛΑΘΟΣ")
            put(
                "question",
                "Οι επαναστάσεις που έγιναν στην Ευρώπη από το 1820 έως το 1848 σηματοδότησαν το ξεκίνημα μιας νέας εποχής. Οι λόγοι αποτυχίας των επαναστατικών κινημάτων του 1848 σχετίζονται με την έλλειψη οικονομικών μέσων για την υποστήριξή τους και η απόλυτη συνοχή και ταύτιση στόχων και απόψεων των επαναστατών που τους μετέτρεψε σε νωθρούς διεκδικητές των εθνικών αιτημάτων τους."
            )
        }
        val values60 = ContentValues().apply {
            put("correctAns", 1)
            put(
                "explanations",
                "Κατά το μεγαλύτερο μέρος του 19ου αιώνα στην Ιταλική Χερσόνησο υπήρχαν πολλά διαφορετικά κράτη. Το μοναδικό στο οποίο βασίλευε Ιταλός μονάρχης ήταν το βασίλειο του Πεδεμόντιου και της Σαρδηνίας, στο οποίο βασίστηκε σε μεγάλο βαθμό η ενοποίηση των ιταλικών κρατιδίων με στόχο τη δημιουργία ενός ενιαίου δημοκρατικού ιταλικού κράτους. Στα 1859-1860 το Πεδεμόντιο απέσπασε από την Αυστρία περιοχές της Βόρειας Ιταλίας, ενώ ταυτόχρονα κηρύχθηκε επανάσταση στη νότια Ιταλία με στόχο την ένωση των περιοχών αυτών με το Πεδεμόντιο. Έτσι το 1861 σχηματίστηκε το ενιαίο βασίλειο της Ιταλίας, ενώ μέχρι το 1870 το νέο κράτος έλαβε τη μορφή που έχει σήμερα η Ιταλία. \r\nΣτο γερμανικό χώρο τον 19ο αιώνα συνυπήρχαν δύο ισχυρά κράτη η Αυστρία και η Πρωσία καθώς και πολλά μικρά κρατίδια. Ο Μπίσμαρκ, πρωθυπουργός (καγκελάριος) της Πρωσίας προσπάθησε να επιταχύνει την ενοποίηση της Γερμανίας επιδιώκοντας σύγκρουση με την Αυστρία. Το 1866 τα πρωσικά στρατεύματα συνέτριψαν τους Αυστριακούς , ιδρύοντας τη βόρεια Γερμανική Συνομοσπονδία στην οποία δέσποζε η Πρωσία, ενώ τα υπόλοιπα μικρά ανεξάρτητα κρατίδια συμφώνησαν ότι σε περίπτωση πολέμου  οι στρατοί τος θα διοικούνταν από το βασιλιά της Πρωσίας. Το 1870 ο Μπίσμαρκ προκάλεσε πόλεμο με τη Γαλλία στον οποίο συμμετείχαν όλοι οι Γερμανοί με στόχο την εθνική ενότητα. Το 1871 οι γερμανοί ηγεμόνες ανακήρυξαν αυτοκράτορα της Γερμανίας τον βασιλιά της Πρωσίας που σήμανε τη δημιουργία ενός ανεξάρτητου γερμανικού κράτους."
            )
            put("optionOne", "Α. ΣΩΣΤΟ")
            put("optionTwo", "Β. ΛΑΘΟΣ")
            put(
                "question",
                "Τα εθνικά κράτη όπως έχουν διαμορφωθεί σήμερα είναι αποτέλεσμα διεργασιών που συνέβησαν κατά τη διάρκεια του 19ου αιώνα και είχαν ως αφετηρία τη Γαλλική Επανάσταση. Προκειμένου να συγκροτηθεί ένα εθνικό κράτος υπήρξαν πολεμικές συγκρούσεις, εξεγέρσεις, διαπραγματεύσεις, ιδεολογικές ζυμώσεις και φυσικά χρόνος."
            )
        }
        val values61 = ContentValues().apply {
            put("correctAns", 1)
            put(
                "explanations",
                "Με τον όρο αποικιοκρατία εννοούμε συνήθως την περίοδο 1870-1914 στην οποία έλαβε χώρα η υπερπόντια επέκταση των ευρωπαϊκών κρατών αλλά και η εξάπλωση της ηγεμονίας των Η.Π.Α και σε μικρότερη κλίμακα, της Ιαπωνίας. Το παραπάνω χρονικό όριο δεν αποκλείει το γεγονός ότι υπήρχε αποίκηση περιοχών και πριν το 1870. Από το 16ο αιώνα οι Ευρωπαίοι είχαν ιδρύσει αποικίες σε καίρια σημεία της γης. Η νέα όμως μορφή αποικιοκρατίας δεν είχε να κάνει μόνο με εξερευνήσεις, αλλά και κατακτητικές επιχειρήσεις, με άγριο αποικιακό ανταγωνισμό, με πολέμους και οικονομική εκμετάλλευση. Τη δεκαετία μάλιστα του 1890, άρχισε να χρησιμοποιείται ευρέως και ο όρος «ιμπεριαλισμός» (imperium, λατιν.: εξουσία) προκειμένου να εκφράσει την αποικιακή διείσδυση των ισχυρών δυνάμεων. Το 1914 λοιπόν, η Ευρώπη ήταν στην κυριολεξία ο ομφαλός της γης. Το 80% της ξηράς του πλανήτη βρισκόταν κάτω από τον διοικητικό, οικονομικό, πολιτικό και πολιτιστικό έλεγχο των Ευρωπαίων. \r\n\r\nΟι Ευρωπαίοι θεώρησαν τον εαυτό τους ανώτερο από τους άλλους και ως τέτοιοι επιζήτησαν να μεταδώσουν τα ήθη και τις ιδέες τους, τον ευρωπαϊκό πολιτισμό  αλλά και τις αρχές των χριστιανικών θρησκειών. Ταυτόχρονα εκμεταλλεύονταν τις πρώτες ύλες των αποικιοκρατούμενων περιοχών, τα πολύτιμα μέταλλα και λίθους ακόμα και τρόφιμα τα οποία εισήγαγαν στην Ευρώπη, ενώ  παράλληλα διοχέτευαν τα βιομηχανικά προϊόντα τους στις αγορές αυτών των χωρών. Πολλοί ευρωπαίοι εγκαταστάθηκαν στις αποικίες με σκοπό να αποκτήσουν οικονομική δύναμη και κύρος, αγαθά που στερούνταν στον τόπο προέλευσής τους. \r\nΤο τέλος του Α’ Παγκοσμίου Πολέμου σηματοδοτεί την αρχή της παρακμής των αποικια-\r\nκών καθεστώτων. Σύμβολο του αγώνα κατά των αποικιοκρατών αναδείχθηκε ο Μοχάτμα\r\nΓκάντι (Mohandas K. Gandhi, 1869-1948). Μετά το Β’ Παγκόσμιο Πόλεμο οι αποικιακές αυτοκρατορίες άρχισαν να διαλύονται και πολλά αποικιακά κράτη αποκτούσαν την ανεξαρτησία τους, όμως  οι νέες χώρες που δημιουργήθηκαν αδυνατούσαν να οργανώσουν μία εύρυθμη πολιτική και οικονομική ζωή.\r\n\r\nΟι αιτίες αποαποικιοποίησης ήταν στρατιωτικές, οικονομικές και πολιτικο-ιδεολογικές. Τα εθνικιστικά κινήματα που άρχισαν να ξεπηδούν στις αποικιοκρατούμενες χώρες στοίχιζαν στα ευρωπαϊκά κράτη ζωές αλλά και χρήμα, προκειμένου να συντηρήσουν τους στρατούς τους και παράλληλα οι ευρωπαϊκές κυβερνήσεις δεν ήθελαν να διακινδυνεύσουν την πολιτική σταθερότητα στο εσωτερικό των χωρών τους."
            )
            put("optionOne", "Α. ΣΩΣΤΟ")
            put("optionTwo", "Β. ΛΑΘΟΣ")
            put(
                "question",
                "Η αποικιοκρατία αποτέλεσε σημαντική πτυχή της πολιτικής των ισχυρών κρατών για να\r\nαυξήσουν τη δύναμη τους μέσα από την εδαφική κατάκτηση, την οικονομική εκμετάλλευση, την πολιτιστική κυριαρχία. Η ευρωπαϊκή ήπειρος πρωτοστάτησε στο διαμελισμό και τη διανομή των εδαφών οδηγώντας τις αποικιοκρατούμενες χώρες σε μία ανεπανόρθωτη εξαθλίωση."
            )
        }
        val values62 = ContentValues().apply {
            put("correctAns", 1)
            put(
                "explanations",
                "Ο Α΄ Παγκόσμιος Πόλεμος, επίσης γνωστός ως ο Μεγάλος Πόλεμος (αγγλ. Great War, γαλλ. Grande Guerre), όπως λεγόταν πριν το ξέσπασμα του Δεύτερου Πολέμου, ήταν μια γενικευμένη σύγκρουση των Ευρωπαϊκών Δυνάμεων που διήρκεσε από τον Ιούλιο του 1914 ως τις 11 Νοεμβρίου 1918. Στην ουσία ήταν μία μεγάλη ενδοευρωπαϊκή διένεξη με τα κύρια μέτωπα στη Γηραιά Ήπειρο, η επέκτασή της ωστόσο και στην περιφέρεια, με ενεργό συμμετοχή αποικιακών στρατευμάτων -με την εμπλοκή ακόμα και αμερικανικών-, της προσέδωσαν τελικά την έννοια του παγκοσμίου.\r\nΟι Ενωμένες Δυνάμεις, καλούμενες και Δυνάμεις της Αντάντ (κυρίως η Μεγάλη Βρετανία, η Γαλλία, από το 1915 η Ιταλία και ως τις αρχές του 1918 η Ρωσία και, από το 1917, οι ΗΠΑ) νίκησαν τις Κεντρικές Δυνάμεις καλούμενες και Τριπλή Συμμαχία, (Γερμανία, Αυστροουγγαρία, Οθωμανική Αυτοκρατορία και Βουλγαρία) και οδήγησαν αφενός στην κατάρρευση τεσσάρων αυτοκρατοριών και σε ριζικές αλλαγές στον χάρτη της Ευρώπης, εκ του κατακερματισμού αυτών, αφετέρου στη μεγάλη Ρωσική Επανάσταση και σε τελική φάση τη δημιουργία της Κοινωνίας των Εθνών.\r\n\r\nΤα αίτια πρέπει να αναζητηθούν στις οικονομικές συνθήκες της εποχής και στις επεκτατικές βλέψεις των διαφόρων κρατών, που είχαν ως αποτέλεσμα τη δημιουργία ανταγωνισμού μεταξύ τους. Ταυτόχρονα, η γαλλική πολιτική της «ρεβάνς», δηλαδή η επιθυμία της Γαλλίας να αποκαταστήσει το γόητρό της και να ανακτήσει την Αλσατία και τη Λωρραίνη, (που είχε χάσει στο Γαλλογερμανικό πόλεμο του 1870 - 1871) είχε δημιουργήσει ένταση στις σχέσεις της με τη Γερμανία. Την ίδια εποχή, η Αυστροουγγαρία βρισκόταν σε ανταγωνισμό με τη Ρωσία σχετικά με την κυριαρχία στα Βαλκάνια. Η Ρωσία, από την άλλη πλευρά, επιθυμούσε να βρει διέξοδο στη Μεσόγειο, υποστήριζε την κίνηση του πανσλαβισμού και θεωρούσε τον εαυτό της φυσικό προστάτη των ορθόδοξων λαών των Βαλκανίων, πράγματα που έβρισκαν αντίθετες τη Γερμανία και την Αυστροουγγαρία.\r\n\r\n Σχεδόν δέκα εκατομμύρια στρατιώτες πέθαναν ως αποτέλεσμα των εχθροπραξιών. Ο αριθμός αυτός υπερβαίνει κατά πολύ το συνολικό αριθμό των στρατιωτών που πέθαναν στους πολέμους των προηγούμενων εκατό ετών."
            )
            put("optionOne", "Α. ΣΩΣΤΟ")
            put("optionTwo", "Β. ΛΑΘΟΣ")
            put(
                "question",
                "Ο Α΄ Παγκόσμιος Πόλεμος ήταν ένας από τους πιο καταστροφικούς πολέμους στη σύγχρονη ιστορία. Ήταν μια φρικιαστική τραγωδία για την ανθρωπότητα, μια σύγκρουση ασύγκριτη προς οποιαδήποτε προηγούμενη, τόσο ως προς τον αριθμό των εμπλεκομένων, όσο και ως προς τις δαπάνες σε χρήμα και ανθρώπινες ζωές. Καταλυτικοί παράγοντες έκρηξης του Α’ Παγκοσμίου Πολέμου υπήρξε ο ιμπεριαλισμός, ο εθνικισμός και ο μιλιταρισμός."
            )
        }
        val values63 = ContentValues().apply {
            put("correctAns", 2)
            put(
                "explanations",
                "Η κοινωνική και οικονομική αναταραχή που ακολούθησε τον Α' Παγκόσμιο Πόλεμο αποσταθεροποίησε έντονα τη νεοϊδρυθείσα δημοκρατία της Γερμανίας καθώς αυτή έτυχε σκληρότατης μεταχείρισης από τους νικητές: έχασε όλες τις αποικίες της και υποχρεώθηκε να διαλύσει σχεδόν πλήρως το στρατό της και να πληρώσει υπέρογκες πολεμικές αποζημιώσεις, που τη γονάτισαν ˙ ξένες στρατιωτικές δυνάμεις θα εγκαθίσταντο πλέον εντός της χώρας, στα δυτικά της σύνορα, προκειμένου να αποτρέψουν νέα εισβολή της στο Βέλγιο ή τη Γαλλία, ενώ ανατολικά ένα τμήμα της αποσπάστηκε για να δημιουργηθεί η Πολωνία. Ως επιστέγασμα, αναγκάστηκε να αναλάβει εξ ολοκλήρου και αποκλειστικά την ηθική και πολιτική ευθύνη για την έναρξη του πολέμου (άρα και για όλους τους θανάτους και τις καταστροφές που ακολούθησαν), αποδεχόμενη έτσι ένα στίγμα ενώπιον όλης της ανθρωπότητας. Η ταπεινωτική αυτή συμπεριφορά των συμμάχων απέναντι στην ηττημένη Γερμανία εξόργισε φυσικά πολλούς Γερμανούς και δημιούργησε τις προϋποθέσεις για να ριζώσει 15 χρόνια αργότερα η χιτλερική προπαγάνδα, που μεταξύ άλλων υποσχόταν να τιμωρήσει τους εχθρούς της Γερμανίας και να ξαναδώσει στο γερμανικό λαό τη χαμένη του αξιοπρέπεια."
            )
            put("optionOne", "Α. ΣΩΣΤΟ")
            put("optionTwo", "Β. ΛΑΘΟΣ")
            put(
                "question",
                "Μετά την καταστροφή που προκάλεσε ο Α’ Παγκόσμιος Πόλεμος, οι νικήτριες Δυτικές Δυνάμεις επέβαλαν μια σειρά συνθηκών με σκληρούς όρους στα ηττημένα έθνη. Οι συνθήκες αυτές αφαιρούσαν από τις Κεντρικές Δυνάμεις (Γερμανία, Αυστροουγγαρία και αργότερα Οθωμανική Τουρκία και Βουλγαρία) σημαντικά εδάφη, όμως δεν επέβαλαν  στους ηττημένους την καταβολή πολεμικών αποζημιώσεων και οι Γερμανοί θεώρησαν ότι οι όροι που επιβλήθηκαν με τις συνθήκες ειρήνης από τους νικητές ευνοούσαν ιδιαίτερα τη χώρα τους  που είχε προκαλέσει το Μεγάλο Πόλεμο."
            )
        }
        val values64 = ContentValues().apply {
            put("correctAns", 2)
            put(
                "explanations",
                "Η Κοινωνία των Εθνών (συντομογραφικά ΚτΕ, Κ.τ.Ε. και στα αγγλικά League of Nations) ήταν Διεθνής Οργανισμός - Σύνδεσμος που ιδρύθηκε το 1919, αμέσως μετά τον Α΄ Παγκόσμιο Πόλεμο, στο Παρίσι. Ιδρύθηκε ως αποτέλεσμα της Συνθήκης των Βερσαλλιών κατόπιν αμερικανικής πρωτοβουλίας και σημείωσε σταθμό στην εξέλιξη των διεθνών σχέσεων, καθώς υπήρξε η πρώτη προσπάθεια για συνεννόηση όλων των κρατών πάνω στα προβλήματα που απασχολούν την ανθρωπότητα. Στο απόγειό του, μεταξύ 28 Σεπτεμβρίου 1934 και έως τις 23 Φεβρουαρίου 1935, είχε 58 χώρες-μέλη.\r\nΗ Κοινωνία των Εθνών δεν ήταν ένας οργανισμός υπερ-κρατικός, γιατί θα επισκίαζε το εθνικό γόητρο των λαών. Ήταν ένας μηχανισμό-θεσμός με στόχο την προώθηση της διεθνούς συνεργασίας και την αποφυγή ενός νέου πολέμου, ενώ κάθε κράτος έμενε κυρίαρχο στη ρύθμιση των εσωτερικών υποθέσεών του. Κύριο όργανο της ήταν η Γενική Συνέλευση με αντιπροσώπευση όλων των χωρών που ήθελαν να μετέχουν. Οι χώρες μέλη υποσχέθηκαν να ανταλλάσσουν μεταξύ τους πληροφορίες για προγράμματα εξοπλισμών, να καταβάλλουν τις καλύτερες προσπάθειές τους για να βελτιώσουν τις συνθήκες εργασίας στις χώρες τους, να συνεργάζονται ως προς τον έλεγχο των μέτρων κατά των ασθενειών και της δουλείας. \r\nΗ έναρξη του Β΄ Παγκοσμίου Πολέμου απέδειξε ότι ο Σύνδεσμος είχε αποτύχει στον πρωταρχικό σκοπό του, που ήταν η αποφυγή κάθε Παγκόσμιου Πολέμου στο μέλλον. Μετά το τέλος του Δευτέρου Παγκοσμίου Πολέμου ο Οργανισμός των Ηνωμένων Εθνών (ΟΗΕ) θα αντικαταστήσει τον Σύνδεσμο της Κοινωνίας των Εθνών, που καταργήθηκε επίσημα το 1946."
            )
            put("optionOne", "Α. ΣΩΣΤΟ")
            put("optionTwo", "Β. ΛΑΘΟΣ")
            put(
                "question",
                "Ο θεσμός της Κοινωνίας των Εθνών είχε στόχο την προαγωγή της ειρήνης και της «συλλογικής ασφάλειας» των πολιτών, όμως καταργούσε την αυτενέργεια και απαγόρευε στις χώρες μέλη τη διευθέτηση των εσωτερικών υποθέσεων τους καταστρατηγώντας έτσι την ανεξαρτησία τους, ενώ παράλληλα προωθούσε την Παγκοσμιοποίηση."
            )
        }
        val values65 = ContentValues().apply {
            put("correctAns", 2)
            put(
                "explanations",
                "Οι βαρύτατες πολεμικές αποζημιώσεις που επιβλήθηκαν μετά τον Α’ Παγκόσμιο Πόλεμο, σε συνδυασμό με μια γενικευμένη περίοδο πληθωρισμού στην Ευρώπη κατά τη δεκαετία του ’20 –μία ακόμη άμεση επίπτωση ενός καταστροφικού σε επίπεδο υλικών αγαθών πολέμου- προκάλεσαν βαθμιαία αυξανόμενο υπερπληθωρισμό του γερμανικού Reichsmark (μάρκο του Ράιχ) έως το 1923. Αυτή η υπερπληθωριστική περίοδος, σε συνδυασμό με τις επιπτώσεις της Μεγάλης Ύφεσης (που ξεκίνησε το 1929) υπονόμευσε σημαντικά τη σταθερότητα της γερμανικής οικονομίας, εξανεμίζοντας τις προσωπικές αποταμιεύσεις της μεσαίας τάξης και προκαλώντας μαζική ανεργία. \r\nΟι δυσχέρειες που προκλήθηκαν από τις κοινωνικές και οικονομικές αναταραχές στον απόηχο του Α' Παγκοσμίου Πολέμου, οι επαχθείς όρους της ειρήνης, οι προσπάθειες των δυτικοευρωπαϊκών δυνάμεων να περιθωριοποιήσουν τη Γερμανία καθώς και ο αδικαιολόγητος φόβος της γερμανικής μεσαίας τάξης για ενδεχόμενη κομμουνιστική επέλαση, οδήγησε στη δημιουργία πολλών ακροδεξιών κομμάτων στη Γερμανία. Οι ίδιες συνθήκες  έστρεψαν τον λαό σε μια πιο απολυταρχική κατεύθυνση, μια μορφή ηγεσίας την οποία τελικά οι Γερμανοί ψηφοφόροι βρήκαν στον Αδόλφο Χίτλερ και το Εθνικοσοσιαλιστικό Κόμμα του. Παρόμοιες συνθήκες ωφέλησαν, επίσης, δεξιά απολυταρχικά και ολοκληρωτικά συστήματα στην Ανατολική Ευρώπη, ξεκινώντας από τους ηττημένους του Ά’ Παγκοσμίου Πολέμου, και τελικά οδήγησαν στην αύξηση της ανοχής και της συγκατάθεσης υπέρ του βίαιου αντισημιτισμού και των διακρίσεων κατά εθνικών μειονοτήτων σε ολόκληρη την περιοχή."
            )
            put("optionOne", "Α. ΣΩΣΤΟ")
            put("optionTwo", "Β. ΛΑΘΟΣ")
            put(
                "question",
                "Οι οικονομικές δυσκολίες που αντιμετώπιζαν μετά  τον Α΄ Παγκόσμιο Πόλεμο οι Γερμανοί,  η κοινωνική δυσαρέσκεια, η μαζική ανεργία, η ηθική και εθνική ταπείνωση της χώρας τους από τους νικητές του πολέμου, έστρεψαν τα κατώτερα και τα μεσαία κοινωνικά στρώματα ενάντια στον απολυταρχισμό του Χίτλερ και των οπαδών του και ενίσχυσαν την επικράτηση της αριστερής ιδεολογίας και την άνοδο του κομμουνισμού."
            )
        }
        val values66 = ContentValues().apply {
            put("correctAns", 1)
            put(
                "explanations",
                "Στις ΗΠΑ μέσα σε λίγα χρόνια διπλασιάστηκε η βιομηχανική παραγωγή και το μέσο εισόδημα. Το χρηματιστήριο της Ν. Υόρκης είχε συνεχή άνοδο, όταν, όμως, τον Οκτώβριο του 1929, μεγάλοι επενδυτές άρχισαν να πουλούν μετοχές, επήλθε οικονομικός πανικός και έγινε το γνωστό κράχ (=πτώχευση). Μέχρι το 1931 έκλεισαν χιλιάδες επιχειρήσεις και χιλιάδες άνθρωποι έμειναν άνεργοι. Η κρίση επεκτάθηκε και στην Ευρώπη, γιατί οι αμερικανικές τράπεζες απέσυραν τα κεφάλαιά που είχαν διαθέσει με τη μορφή δανείων. Η οικονομική κρίση ακολουθήθηκε από μια ταχεία κάμψη της βιομηχανικής και αγροτικής παραγωγής, της απασχόλησης και του εμπορίου. Αλυσιδωτά οι επιπτώσεις ήταν σημαντικές και εμφανείς για όλο τον κόσμο. Το μέγεθος και ο πολυδιάστατος χαρακτήρας της κρίσης αποτυπώνεται στις ποικίλες συνέπειες και επιπτώσεις της στην οικονομία, την κοινωνία και το πολιτικό σύστημα. \r\nΗ κρίση Η μεγάλη κρίση τερματίστηκε σε διαφορετικό χρόνο ανά χώρα. Οι περισσότερες χώρες εφήρμοσαν προγράμματα ανακούφισης και η πολιτική τους ζωή πέρασε αναταραχές, εξωθώντας την ιδεολογία στα άκρα. Σε ορισμένα κράτη, οι απελπισμένοι πολίτες στράφηκαν προς δημαγωγούς εθνικιστές, όπως τον Αδόλφο Χίτλερ, με αποτέλεσμα την έναρξη του 2ου παγκοσμίου πόλεμο έπληξε σχεδόν το σύνολο των οικονομικών δραστηριοτήτων. Τα μεσαία αστικά στρώματα, με τη χρεοκοπία των επιχειρήσεων τους, χάνουν την οικονομική τους υπόσταση και προλεταριοποιούνται. Η κοινωνική κρίση αρχίζει να μεταμορφώνεται σε ιδεολογική. Σε Γερμανία και Ιταλία εξαιτίας της αδυναμίας του παλαιού πολιτικού συστήματος, της οικονομικής κρίσης, της ανεργίας, και του αισθήματος εθνικής ταπείνωσης γεννήθηκαν και κέρδισαν έδαφος ακραίες ιδεολογίες. Η ναζιστική και η φασιστική με κορυφαίους εκφραστές τον Αδόλφο Χίλτερ και τον Μπενίτο Μουσολίνι, δύο δικτάτορες οι οποίοι κατέλαβαν την εξουσία σε Γερμανία και Ιταλία και υπόσχονταν να καταστήσουν τις χώρες τους υπερδυνάμεις."
            )
            put("optionOne", "Α. ΣΩΣΤΟ")
            put("optionTwo", "Β. ΛΑΘΟΣ")
            put(
                "question",
                "Μετά την οικονομική κρίση του 1929 οι περισσότερες ευρωπαϊκές χώρες αδυνατούσαν να αντιμετωπίσουν τα οικονομικά προβλήματα, τα οποία προκαλούσαν κοινωνικές εντάσεις στο εσωτερικό και έπλητταν το γόητρο τους στις διεθνείς οικονομικές σχέσεις και εξωθούσαν τους πολίτες τους σε ακραίες ιδεολογίες όπως ο φασισμός και ο ναζισμός."
            )
        }
        val values67 = ContentValues().apply {
            put("correctAns", 1)
            put(
                "explanations",
                "Ο Δεύτερος Παγκόσμιος Πόλεμος είναι ο μεγαλύτερος πόλεμος και αυτός που είχε τον υψηλότερο αριθμό νεκρών -κυρίως αμάχων- στην Ιστορία. Μέχρι σήμερα εκτιμάται πως εκ των βασικότερων αιτιών- αν όχι η πιο καταλυτική- εκδήλωσης του Πολέμου ήταν ο τρόπος που έληξε ο Α′ Παγκόσμιος Πόλεμος.  Συνολικά διήρκεσε 6 χρόνια και 1 ημέρα (1η Σεπτεμβρίου 1939 έως 2 Σεπτεμβρίου 1945). Διεξήχθη σχεδόν σε όλο τον κόσμο: Ευρώπη, Ειρηνικό, Ατλαντικό, ΝΑ Ασία, Κίνα, Μέση Ανατολή, Μεσόγειο, Βόρεια Αφρική, Κέρας της Αφρικής, Αυστραλία\r\nΟ Δεύτερος Παγκόσμιος Πόλεμος περιγράφεται συχνά ως «ολοκληρωτικός πόλεμος» στον οποίο εκατομμύρια άνθρωποι έχασαν τη ζωή τους σε μαζικές εκτελέσεις, εκτοπίσεις και στρατόπεδα συγκέντρωσης ή από πείνα, καταναγκαστικά έργα και βομβαρδισμούς. Ερειπωμένες πόλεις, κατεστραμμένες οικονομίες, βαθύ αίσθημα φρίκης και απελπισίας ήταν μερικές από τις συνέπειες του πολέμου για όλο τον κόσμο, ενώ για πρώτη φορά στην ιστορία χρησιμοποιήθηκαν νέα όπλα μαζικής καταστροφής, ανάμεσά τους και η ατομική βόμβα. \r\nΌταν ο  πόλεμος τελείωσε το 1945, ακολούθησε μια περίοδος ανασυγκρότησης των χωρών, όμως και ένας νέος διχασμός ξεκίνησε γνωστός ως  «Ψυχρός Πόλεμος» που  έφερε αντιμέτωπες τις  ΗΠΑ και την ΕΣΣΔ, ο ανταγωνισμός των οποίων επηρέασε για μια ακόμα φορά όλο τον κόσμο."
            )
            put("optionOne", "Α. ΣΩΣΤΟ")
            put("optionTwo", "Β. ΛΑΘΟΣ")
            put(
                "question",
                "Η εξασθένηση του διεθνούς ρόλου της Ευρώπης και η αποδυνάμωση της διεθνούς θέσης της, που είχε ξεκινήσει με τον Α‘ Παγκόσμιο πόλεμο, επισφραγίστηκε μετά τον Β‘ Παγκόσμιο πόλεμο. Η κατεστραμμένη Ευρώπη του 1945 ήταν, πλέον, αντικείμενο ανταγωνισμού των δύο νέων υπερδυνάμεων, των ΗΠΑ και της Σοβιετικής Ένωσης."
            )
        }
        val values68 = ContentValues().apply {
            put("correctAns", 2)
            put(
                "explanations",
                "Όλες οι χώρες που κατακτήθηκαν από τις δυνάμεις του Άξονα δοκιμάστηκαν σκληρά και οι κατακτημένοι πληθυσμοί υπέφεραν από τις στερήσεις, τις λεηλασίες, την καταπίεση και τις βιαιότητες. Ιδιαίτερα σκληρή τύχη είχαν εκατομμύρια άνθρωποι στην ανατολική Ευρώπη.  \r\nΜέχρι το 1945, οι Γερμανοί και οι συνεργάτες τους δολοφόνησαν περίπου δύο στους τρεις Ευρωπαίους Εβραίους ως μέρος της \"Τελικής Λύσης\". Η \"Τελική Λύση\" ήταν η ναζιστική πολιτική την εξόντωση των Εβραίων τους οποίους μετέφεραν από τις κατακτημένες χώρες κατά εκατομμύρια  σε στρατόπεδα θανάτου. Την ίδια τύχη είχαν και πολλοί αιχμάλωτοι πολέμου από τις χώρες της ανατολικής Ευρώπης, αλλά και άλλοι, που οι ναζί τους θεωρούσαν «υπάνθρωπους». Οι Ναζί φρονούσαν ότι οι Άριοι Γερμανοί ήταν μια βιολογικά ανώτερη φυλή, προορισμένη να υποτάξει την Ευρώπη. \r\nΥπό το ναζιστικό καθεστώς, εκατομμύρια άνθρωποι δολοφονήθηκαν μέσω συστηματικών κοινωνικών και εθνοτικών εκκαθαρίσεων.  Οι γερμανικές ναζιστικές αρχές εκτός των Εβραίων, στράφηκαν εναντίον και άλλων «φυλετικά/βιολογικά κατώτερων» πληθυσμιακών ομάδων: λόγω των πολιτικών φρονημάτων, της ιδεολογίας, και των σεξουαλικών προτιμήσεών τους. Από τα πρώτα χρόνια του ναζιστικού καθεστώτος, ομοφυλόφιλοι και όσοι κρίθηκαν κοινωνικά ανεπιθύμητοι, διώκονταν. Μεταξύ αυτών ήταν οι Ρομά (Τσιγγάνοι), άτομα με αναπηρίες, Πολωνοί, Σοβιετικοί πολίτες, κομμουνιστές, σοσιαλιστές, μάρτυρες του Ιεχωβά και ομοφυλόφιλοι. Η πλειοψηφία αυτών των ανθρώπων πέθαινε από τον εγκλεισμό και τις κακουχίες."
            )
            put("optionOne", "Α. ΣΩΣΤΟ")
            put("optionTwo", "Β. ΛΑΘΟΣ")
            put(
                "question",
                "Το Ολοκαύτωμα ήταν μια παρορμητική κρατική πολιτική διώξεων και εξόντωσης από το ναζιστικό καθεστώς και τους συνεργάτες του που προέκυψε μέσα από τα τεκταινόμενα του Β’ Παγκοσμίου Πολέμου. Κατά τη διάρκεια του Ολοκαυτώματος, οι γερμανικές αρχές για λόγους εκδίκησης και αντιποίνων προς τους αντιπάλους τους στοχοποίησαν και εξόντωσαν πληθυσμιακές ομάδες λόγω της υποτιθέμενης φυλετικής και βιολογικής κατωτερότητάς τους, αλλά και για λόγους πολιτικούς, ιδεολογικούς και συμπεριφοριστικούς."
            )
        }
        val values69 = ContentValues().apply {
            put("correctAns", 2)
            put(
                "explanations",
                "Η θηριωδία του πολέμου επανέφερε την ιδέα δημιουργίας ενός διεθνούς οργανισμού που θα ρύθμιζε τις διαφορές μεταξύ των κρατών αποτρέποντας νέες συγκρούσεις σε αντικατάσταση της Κοινωνία των Εθνών. Στο πλαίσιο αυτό το 1945ιδρύθηκε ο Οργανισμός Ηνωμένων Εθνών (ΟΗΕ) με τη συμμετοχή πενήντα ένα κρατών. Στην ολομέλεια των Ηνωμένων Εθνών επρόκειτο να αντιπροσωπεύονται όλα τα έθνη, όμως προβλεπόταν η ύπαρξη ενός μικρότερου συλλογικού οργάνου που θα λάμβανε τις αποφάσεις, το Συμβούλιο Ασφαλείας, αποτελούμενο από 11 μέλη αρχικά 17 αργότερα, από τα οποία πέντε μόνιμα (: Αγγλία, Γαλλία, ΗΠΑ, Κίνα, Σοβιετική Ένωση).  Με το σκεπτικό ότι η ανάσχεση ενός εισβολέα είναι καθήκον των μεγάλων δυνάμεων   δόθηκε σε αυτές το δικαίωμα να έχουν και τον πρώτο λόγο (dominant voice) στις αποφάσεις. Σχεδόν όλη η εξουσία για τα μεγάλα θέματα συγκεντρώθηκε στο Συμβούλιο Ασφαλείας και καμιά σημαντική απόφαση δεν μπορούσε να ληφθεί αν δεν συμφωνούσαν τα πέντε μόνιμα μέλη του Συμβουλίου.  \r\nΣκοποί του ΟΗΕ αποφασίστηκε να είναι: η διαφύλαξη της ειρήνης, η προστασία των ανθρώπινων δικαιωμάτων, η εξασφάλιση ίσων δικαιωμάτων για όλους τους λαούς, η φροντίδα για τους πρόσφυγες, η προστασία του περιβάλλοντος. Ο ΟΗΕ, ωστόσο, έγινε από νωρίς πεδίο ανταγωνισμού των ισχυρών, κυρίως των ΗΠΑ και της Σοβιετικής Ένωσης. Σε ορισμένες περιπτώσεις πέτυχε τους στόχους του. Δεν ήταν λίγες, όμως, οι φορές που αποδείχθηκε αδύναμος να επιβάλει το διεθνές δίκαιο. Σημαντικό υπήρξε και εξακολουθεί να είναι στις μέρες μας το έργο του ΟΗΕ στην παροχή ανθρωπιστικής βοήθειας και στη διάσωση της πολιτιστικής κληρονομιάς."
            )
            put("optionOne", "Α. ΣΩΣΤΟ")
            put("optionTwo", "Β. ΛΑΘΟΣ")
            put(
                "question",
                "Ο Ο.Η.Ε στόχο είχε τη διαφύλαξη της παγκόσμια ειρήνης και ασφάλειας και της καλλιέργειας  φιλικών σχέσεων μεταξύ των εθνών, αλλά και την παραδειγματική τιμωρία των δυνάμεων του Άξονα που προκάλεσαν στην ανθρωπότητα τα δεινά του Β΄ Παγκοσμίου Πολέμου."
            )
        }
        val values70 = ContentValues().apply {
            put("correctAns", 1)
            put(
                "explanations",
                "Το ΝΑΤΟ είναι στρατιωτική αμυντική συμμαχία χωρών της Δύσης, που έχει σκοπό την ανάπτυξη της συνεργασίας μεταξύ των χωρών-μελών σε διάφορους τομείς (στρατιωτικό, πολιτικό, οικονομικό, κοινωνικό, μορφωτικό), την προώθηση των γεωπολιτικών συμφερόντων και την αποτροπή της ένοπλης επίθεσης εναντίον κάποιας χώρας-μέλους από άλλες. Η συμμαχία αυτή υπογράφτηκε τον Απρίλιο του 1949 στην Ουάσινγκτον από 12 χώρες της Ευρώπης και της βόρειας Αμερικής (Βέλγιο, Μεγάλη Βρετανία, Γαλλία, Δανία, Η.Π.Α., Ισλανδία, Ιταλία, Καναδάς, Λουξεμβούργο, Νορβηγία, Ολλανδία, Πορτογαλία). Σήμερα το ΝΑΤΟ αριθμεί 30 χώρες μέλη οι οποίες διαβουλεύονται και λαμβάνουν αποφάσεις με κοινή συναίνεση για ζητήματα ασφάλειας  σε διάφορους τομείς με γνώμονα τις δημοκρατικές αξίες και την ειρηνική επίλυση των διαφορών.\r\nΗ Ευρωπαϊκή Οικονομική Κοινότητα (ΕΟΚ), όπως ονομαζόταν αρχικά η ΕΚ, ιδρύθηκε στις 25 Μαρτίου 1957 αποσκοπώντας στην εγκαθίδρυση μιας Κοινής Αγοράς με ανοιχτά μεταξύ των μελών της σύνορα και επιτρέποντας την ελεύθερη μετακίνηση εμπορευμάτων, προσώπων, υπηρεσιών, και κεφαλαίων, κατά τα πρότυπα του Διαφωτισμού και της επιγραμματικής εκφράσεως laissez faire, laissez aller, laissez passer. Με την έναρξη ισχύος της Συνθήκης του Μάαστριχτ το 1993 ιδρύθηκε η Ευρωπαϊκή Ένωση, τότε η ΕΟΚ μετονομάστηκε σε Ευρωπαϊκή Κοινότητα, και αποτέλεσε έναν από τους τρεις πυλώνες της Ευρωπαϊκής Ένωσης, ενώ με τη Συνθήκης της Λισαβόνας το 2009, η Ευρωπαϊκή Κοινότητα απορροφήθηκε πλήρως από την Ευρωπαϊκή Ένωση. \r\nΤο 1993  η Ευρωπαϊκή  Ένωση αριθμούσε 12 μέλη με κοινή αμυντική και στρατιωτική πολιτική και περισσότερη ομοιομορφία σε ζητήματα δικαιοσύνης, ασύλου, ελεύθερης διακίνησης μέσα στα όρια της Ένωσης, κοινή πολιτική σε θέματα βιομηχανίας, κατανάλωσης και προστασίας του περιβάλλοντος, σύμφωνα με τις αρχές της Συνθήκη του Μάαστριχτ .  Από τότε νέες τροποποιητικές συνθήκες έχουν επεκτείνει τις αρμοδιότητές της και σταδιακές διευρύνσεις έχουν αυξήσει τον αριθμό των κρατών-μελών της. Η Ευρωπαϊκή ένωση σήμερα αριθμεί 27 μέλη και  θεωρείται  η ισχυρότερη ένωση κρατών μέχρι σήμερα στην παγκόσμια ιστορία, με επιδιώξεις οικονομικού, πολιτικού, κοινωνικού και πολιτιστικού περιεχομένου."
            )
            put("optionOne", "Α. ΣΩΣΤΟ")
            put("optionTwo", "Β. ΛΑΘΟΣ")
            put(
                "question",
                "Μετά την καταστροφή που προκάλεσε ο Β’ Παγκόσμιος Πόλεμος οι λαοί της Ευρώπης επεδίωξαν την εσωτερική ανοικοδόμηση και ανάπτυξη όχι δια μέσου του ανταγωνισμού και της κατάκτησης αλλά μέσα από πολιτική, οικονομική και στρατιωτική συνεργασία. Πλέον η θεσμική κατοχύρωση των δικαιωμάτων και των υποχρεώσεων των Ευρωπαίων πολιτών περνάει μέσα από τη δημιουργία κοινής ευρωπαϊκής ταυτότητας που σέβεται τη διαφορετικότητα και την πολυπολιτισμικότητα."
            )
        }
        val values71= ContentValues().apply{
            put("explanation","Η σωστή παροιμία είναι 'Σαρανταπέντε Γιάννηδες ενός κοκκόρου' γνώση")
            put("question", "Σαρανταπέντε Γιάννηδες ενός ... γνώση")
            put("optionOne","Α. Λαγού")
            put("optionTwo","Β. Κοκκόρου")
            put("optionThree","Γ. Μυρμηγκιού")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values72= ContentValues().apply{
            put("question", "Η σωστή παροιμία είναι 'Σκύλος που γαβγίζει δεν ...")
            put("optionOne","Α. Δαγκώνει")
            put("optionTwo","Β. Τρομάζει")
            put("optionThree","Γ. Φοβίζει")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","1")
        }
        val values73= ContentValues().apply{
            put("question", "Πάντα νέο στο κατάρτι, πάντα γέρο στο...")
            put("optionOne","Α. Τιμόνι")
            put("optionTwo","Β. Πηδάλιο")
            put("optionThree","Γ. Κατάστρωμα")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","1")
        }
        val values74= ContentValues().apply{
            put("question", "Η αλεπού εκατό και το αλεπουδάκι...")
            put("optionOne","Α. Χίλια")
            put("optionTwo","Β. Εκατόν δέκα")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values75= ContentValues().apply{
            put("question", "Έχει ο καιρός γυρίσματα, κι ο χρόνος...")
            put("optionOne","Α. Εβδομάδες")
            put("optionTwo","Β. Κι άλλες μέρες")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","1")
        }
        val values76= ContentValues().apply{
            put("question", "Εγώ καλά παντρεύτηκα κι ας κλαίει ...")
            put("optionOne","Α. Ο γραμπρός")
            put("optionTwo","Β. Όποιος με πήρε")
            put("optionThree","Γ. Η νύφη")
            put("optionFour","Δ. Η πεθερά μου")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values77= ContentValues().apply{
            put("question", "Η γάτα για το ψάρι της, πούλησε ...")
            put("optionOne","Α. Και την ψυχή της")
            put("optionTwo","Β. Τ' αμπέλι της")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values78= ContentValues().apply{
            put("question", "Η τέχνη θέλει μάστορη κι η φάβα θέλει...")
            put("optionOne","Α. Τέχνη")
            put("optionTwo","Β. Λάδι")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values79= ContentValues().apply{
            put("question", "Δεν χορεύει πάντα όποιος πλερώνει τα ...")
            put("optionOne","Α. Τεφτέρια")
            put("optionTwo","Β. Μπουζούκια")
            put("optionThree","Γ. Βιολιά")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","3")
        }
        val values80= ContentValues().apply{
            put("question", "Δε με θέλεις μία οργιά, δε σε θέλω…")
            put("optionOne","Α. Δύο")
            put("optionTwo","Β. Μια τριχιά")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values81= ContentValues().apply{
            put("question", "Ποια είναι η σωστή γραφή της λέξης;")
            put("optionOne","Α. μήνυμα")
            put("optionTwo","Β. μήνιμα")
            put("optionThree","Γ. μύνημα")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","1")
        }
        val values82= ContentValues().apply{
            put("question", "Ποιο είναι το σωστό; Πρέπει να δούμε αν ο διαγωνιζόμενος...")
            put("optionOne","Α. πληρεί τις προϋποθέσεις")
            put("optionTwo","Β. πληροί τις προϋποθέσεις")
            put("optionThree","Γ. πληρή τις προϋποθέσεις")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values83= ContentValues().apply{
            put("question", "Τι σημαίνει η λέξη \"ματαιοπονώ\";")
            put("optionOne","Α. κοπιάζω άδικα")
            put("optionTwo","Β. πονοκεφαλιάζω")
            put("optionThree","Γ. σκέφτομαι άσκοπα")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","1")
        }
        val values84= ContentValues().apply{
            put("question", "Συνώνυμο του \"προπηλακίζω\" είναι το:")
            put("optionOne","Α. βιαιοπραγώ")
            put("optionTwo","Β. συκοφαντώ")
            put("optionThree","Γ. εξυβρίζω")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","3")
        }
        val values85= ContentValues().apply{
            put("question", "Πώς γράφεται η παρακάτω φράση;")
            put("optionOne","Α. απωλωλός πρόβατο")
            put("optionTwo","Β. απολωλός πρόβατο")
            put("optionThree","Γ. απολολός πρόβατο")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values86= ContentValues().apply{
            put("question", "Ποιο είναι το σωστό; Οι τιμές έφτασαν σε...")
            put("optionOne","Α. δυσθεόρατα ύψη")
            put("optionTwo","Β. δυσθεώρατα ύψη")
            put("optionThree","Γ. δυσθεώρητα ύψη")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","3")
        }
        val values87= ContentValues().apply{
            put("question", "Τι σημαίνει το επίθετο \"αδρομερής\";")
            put("optionOne","Α. γενικός")
            put("optionTwo","Β. λεπτομερής")
            put("optionThree","Γ. πρόχειρος")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","1")
        }
        val values88= ContentValues().apply{
            put("question", "Ποιο είναι το σωστό;")
            put("optionOne","Α. απορώ και εξανίσταμαι")
            put("optionTwo","Β. απορώ και εξίσταμαι")
            put("optionThree","Γ. απορώ κα εξινίστιμαι")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values89= ContentValues().apply{
            put("question", "Πώς γράφετα σωστά το παρακάτω ρήμα;")
            put("optionOne","Α. ψιθυρίζω")
            put("optionTwo","Β. ψυθιρίζω")
            put("optionThree","Γ. ψιθιρίζω")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","1")
        }
        val values90= ContentValues().apply {
            put("question", "Ποια από τα ακόλουθα είναι το σωστό;")
            put("optionOne", "Α. διόροφος")
            put("optionTwo", "Β. διόρωφος  ")
            put("optionThree", "Γ. διώροφος  ")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns", "3")
        }
        val values100= ContentValues().apply{
            put("question", "Ποια είναι η σωστή ορθογραφία;")
            put("optionOne","Α. διαχείρηση")
            put("optionTwo","Β. διαχείριση ")
            put("optionThree","Γ. διαχίρειση ")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values91= ContentValues().apply{
            put("question", "Πώς γράφεται η παρακάτω λέξη;")
            put("optionOne","Α. μεγέθυνση ")
            put("optionTwo","Β. μεγένθυση ")
            put("optionThree","Γ. μεγένθιση ")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","1")
        }
        val values92= ContentValues().apply{
            put("question", "Συνώνυμο της λέξης \"αναστατωμένος\":")
            put("optionOne","Α. συγχυσμένος ")
            put("optionTwo","Β. συγχισμένος ")
            put("optionThree","Γ. σιγχυσμένος ")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","1")
        }
        val values93= ContentValues().apply{
            put("question", "Βρείτε τη σωστή oρθογραφία της λέξης:")
            put("optionOne","Α. πόρωση ")
            put("optionTwo","Β. πώρωση ")
            put("optionThree","Γ. πώροση ")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values94= ContentValues().apply{
            put("question", "Η χειρουργική επέμβαση:")
            put("optionOne","Α. εγχείριση ")
            put("optionTwo","Β. εχγείρηση ")
            put("optionThree","Γ. εγχείρυση ")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values95= ContentValues().apply{
            put("question", "Πώς γράφεται η παρακάτω λέξη;")
            put("optionOne","Α. κύρηγμα ")
            put("optionTwo","Β. κύρυγμα ")
            put("optionThree","Γ. κήρυγμα ")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","3")
        }
        val values96= ContentValues().apply{
            put("question", "Ποια είναι η σωστή ορθογραφία της λέξης;")
            put("optionOne","Α. συνονθύλευμα ")
            put("optionTwo","Β. συνοθύλευμα ")
            put("optionThree","Γ. συνονθήλευμα ")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","1")
        }
        val values97= ContentValues().apply{
            put("question", "Βρείτε τη σωστή oρθογραφία:")
            put("optionOne","Α. έρισμα ")
            put("optionTwo","Β. έρησμα ")
            put("optionThree","Γ. έρεισμα ")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","3")
        }
        val values98= ContentValues().apply{
            put("question", "Η ανακωχή λέγεται και:")
            put("optionOne","Α. εκεχιρεία ")
            put("optionTwo","Β. εκεχειρία ")
            put("optionThree","Γ. εκεχειρεία ")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values99= ContentValues().apply{
            put("question", "Πώς γράφεται η παρακάτω λέξη;")
            put("optionOne","Α. συντριβάνι ")
            put("optionTwo","Β. σιντρυβάνι ")
            put("optionThree","Γ. σιντριβάνι ")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","3")
        }
        val values101= ContentValues().apply{
            put("question", "Αγιά Μαρίνα με τα σύκα και Άγιος Λιας με τα…")
            put("optionOne","Α. Καρύδια ")
            put("optionTwo","Β. Σταφύλια ")
            put("optionThree","Γ. Μύγδαλα")
            put("optionFour","Δ. Φουντούκια")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values102= ContentValues().apply{
            put("question", "Βροντάν τα σίδερα, βροντάν κι οι…")
            put("optionOne","Α. Σιδεράδες ")
            put("optionTwo","Β. Σακοράφες ")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values103= ContentValues().apply{
            put("question", "Γλυκάθηκε η γριά στο μέλι, θα φάει και το…")
            put("optionOne","Α. Μελίσσι ")
            put("optionTwo","Β. Μπιζέλι ")
            put("optionThree","Γ. Καρβέλι")
            put("optionFour","Δ. Κουβέλι")
            putNull("optionFive")
            put("correctAns","4")
        }
        val values104= ContentValues().apply{
            put("question", "Όσα δεν φτάνει η αλεπού...")
            put("optionOne","Α. πηδαέι και τα πιάνει  ")
            put("optionTwo","Β. τα κάνει κρεμαστάρια ")
            put("optionThree","Γ. τ' αφήνει εκεί που είναι")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values105= ContentValues().apply{
            put("question", "Στου κουφού την πόρτα...")
            put("optionOne","Α. παρ' την πόρτα και φύγε ")
            put("optionTwo","Β. όσο θέλεις βρόντα  ")
            put("optionThree","Γ.  κανείς δεν θα σ' ανοίξει")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","1")
        }
        val values106= ContentValues().apply{
            put("question", "Ποιά είναι η σωστή φράση;")
            put("optionOne","Α. συνέπηξαν κοινωνίες ")
            put("optionTwo","Β. συνέπτυξαν κοινωνίες ")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","1")
        }
        val values107= ContentValues().apply{
            put("question", "Ποιά είναι η σωστή φράση;")
            put("optionOne","Α. τις είδε ")
            put("optionTwo","Β. τισ οίδε ")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values108= ContentValues().apply{
            put("question", "Ποιά είναι η σωστή φράση;")
            put("optionOne","Α. λανθασμένη απάντηση; ")
            put("optionTwo","Β. λάθος απάντηση ")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","1")
        }
        val values109= ContentValues().apply{
            put("question", "Ποιά είναι η σωστή φράση;")
            put("optionOne","Α. οικονομικοτεχνική μελέτη ")
            put("optionTwo","Β. οικονομοτεχνική μελέτη")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","1")
        }
        val values110= ContentValues().apply{
            put("question", "Ποιά είναι η σωστή φράση;")
            put("optionOne","Α. ορθολογικά")
            put("optionTwo","Β. ορθολογιστικά")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","1")
        }
        val values111= ContentValues().apply{
            put("question", "Ποιά είναι η σωστή φράση;")
            put("optionOne","Α. παμψηφί")
            put("optionTwo","Β. παμψηφεί")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values112= ContentValues().apply{
            put("question", "Ποιά είναι η σωστή φράση;")
            put("optionOne","Α. πάση θυσία")
            put("optionTwo","Β. πάσει θυσία")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","1")
        }
        val values113= ContentValues().apply{
            put("question", "Ποιά είναι η σωστή φράση;")
            put("optionOne","Α. πολύ μεγάλη κίνηση")
            put("optionTwo","Β. πολλή μεγάλη κίνηση")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","1")
        }
        val values114= ContentValues().apply{
            put("question", "Ποιά είναι η σωστή φράση;")
            put("optionOne","Α. πόσες πολλές")
            put("optionTwo","Β. πόσο πολλές")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values115= ContentValues().apply{
            put("question", "Ποιά είναι η σωστή φράση;")
            put("optionOne","Α. προς στιγμής")
            put("optionTwo","Β. προς στιγμή")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values116= ContentValues().apply{
            put("question", "Ποιά είναι η σωστή φράση;")
            put("optionOne","Α. επί θύρας")
            put("optionTwo","Β. επί θύραις")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values117= ContentValues().apply{
            put("question", "Ποιά είναι η σωστή φράση;")
            put("optionOne","Α. εφεύρεση του τηλεφώνου")
            put("optionTwo","Β. ανακάλυψη του τηλεφώνου")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","1")
        }
        val values118= ContentValues().apply{
            put("question", "Ποιά είναι η σωστή φράση;")
            put("optionOne","Α. η υπ’ αριθμόν μία")
            put("optionTwo","Β. η υπ’ αριθμόν ένα")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values119= ContentValues().apply{
            put("question", "Ποιά είναι η σωστή φράση;")
            put("optionOne","Α. εν βρασμό ψυχής")
            put("optionTwo","Β. εν βρασμώ ψυχής")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","2")
        }
        val values120= ContentValues().apply{
            put("question", "Ποιά είναι η σωστή φράση;")
            put("optionOne","Α. γενετικό υλικό")
            put("optionTwo","Β. γεννητικό υλικό")
            putNull("optionThree")
            putNull("optionFour")
            putNull("optionFive")
            put("correctAns","1")
        }



        try {
            if (db != null) {
                db.insert("grHistory_gr", null, values1)
                db.insert("grHistory_gr", null, values2)
                db.insert("grHistory_gr", null, values3)
                db.insert("grHistory_gr", null, values4)
                db.insert("grHistory_gr", null, values5)
                db.insert("grHistory_gr", null, values6)
                db.insert("grHistory_gr", null, values7)
                db.insert("grHistory_gr", null, values8)
                db.insert("grHistory_gr", null, values9)
                db.insert("grHistory_gr", null, values10)
                db.insert("grHistory_gr", null, values11)
                db.insert("grHistory_gr", null, values12)
                db.insert("grHistory_gr", null, values13)
                db.insert("grHistory_gr", null, values14)
                db.insert("grHistory_gr", null, values15)
                db.insert("grHistory_en", null, values16)
                db.insert("grHistory_en", null, values17)
                db.insert("grHistory_en", null, values18)
                db.insert("grHistory_en", null, values19)
                db.insert("grHistory_en", null, values20)
                db.insert("grHistory_en", null, values21)
                db.insert("grHistory_en", null, values22)
                db.insert("grHistory_en", null, values23)
                db.insert("grHistory_en", null, values24)
                db.insert("grHistory_en", null, values25)
                db.insert("grHistory_en", null, values26)
                db.insert("grHistory_en", null, values27)
                db.insert("grHistory_en", null, values28)
                db.insert("grHistory_en", null, values29)
                db.insert("grHistory_en", null, values30)
                db.insert("europeanHistory_en", null, values31)
                db.insert("europeanHistory_en", null, values32)
                db.insert("europeanHistory_en", null, values33)
                db.insert("europeanHistory_en", null, values34)
                db.insert("europeanHistory_en", null, values35)
                db.insert("europeanHistory_en", null, values36)
                db.insert("europeanHistory_en", null, values37)
                db.insert("europeanHistory_en", null, values38)
                db.insert("europeanHistory_en", null, values39)
                db.insert("europeanHistory_en", null, values40)
                db.insert("europeanHistory_en", null, values41)
                db.insert("europeanHistory_en", null, values42)
                db.insert("europeanHistory_en", null, values43)
                db.insert("europeanHistory_en", null, values44)
                db.insert("europeanHistory_en", null, values45)
                db.insert("europeanHistory_en", null, values46)
                db.insert("europeanHistory_en", null, values47)
                db.insert("europeanHistory_en", null, values48)
                db.insert("europeanHistory_en", null, values49)
                db.insert("europeanHistory_en", null, values50)
                db.insert("europeanHistory_gr", null, values51)
                db.insert("europeanHistory_gr", null, values52)
                db.insert("europeanHistory_gr", null, values53)
                db.insert("europeanHistory_gr", null, values54)
                db.insert("europeanHistory_gr", null, values55)
                db.insert("europeanHistory_gr", null, values56)
                db.insert("europeanHistory_gr", null, values57)
                db.insert("europeanHistory_gr", null, values58)
                db.insert("europeanHistory_gr", null, values59)
                db.insert("europeanHistory_gr", null, values60)
                db.insert("europeanHistory_gr", null, values61)
                db.insert("europeanHistory_gr", null, values62)
                db.insert("europeanHistory_gr", null, values63)
                db.insert("europeanHistory_gr", null, values64)
                db.insert("europeanHistory_gr", null, values65)
                db.insert("europeanHistory_gr", null, values66)
                db.insert("europeanHistory_gr", null, values67)
                db.insert("europeanHistory_gr", null, values68)
                db.insert("europeanHistory_gr", null, values69)
                db.insert("europeanHistory_gr", null, values70)
                db.insert("grLang_proverb", null, values71)
                db.insert("grLang_proverb", null, values72)
                db.insert("grLang_proverb", null, values73)
                db.insert("grLang_proverb", null, values74)
                db.insert("grLang_proverb", null, values75)
                db.insert("grLang_proverb", null, values76)
                db.insert("grLang_proverb", null, values77)
                db.insert("grLang_proverb", null, values78)
                db.insert("grLang_proverb", null, values79)
                db.insert("grLang_proverb", null, values80)
                db.insert("grLang_proverb", null, values101)
                db.insert("grLang_proverb", null, values102)
                db.insert("grLang_proverb", null, values103)
                db.insert("grLang_proverb", null, values104)
                db.insert("grLang_proverb", null, values105)
                db.insert("grLang_spell", null, values81)
                db.insert("grLang_spell", null, values82)
                db.insert("grLang_spell", null, values83)
                db.insert("grLang_spell", null, values84)
                db.insert("grLang_spell", null, values85)
                db.insert("grLang_spell", null, values86)
                db.insert("grLang_spell", null, values87)
                db.insert("grLang_spell", null, values88)
                db.insert("grLang_spell", null, values89)
                db.insert("grLang_spell", null, values90)
                db.insert("grLang_spell", null, values91)
                db.insert("grLang_spell", null, values92)
                db.insert("grLang_spell", null, values93)
                db.insert("grLang_spell", null, values94)
                db.insert("grLang_spell", null, values95)
                db.insert("grLang_spell", null, values96)
                db.insert("grLang_spell", null, values97)
                db.insert("grLang_spell", null, values98)
                db.insert("grLang_spell", null, values99)
                db.insert("grLang_spell", null, values100)
                db.insert("grLang_semantics", null, values106)
                db.insert("grLang_semantics", null, values107)
                db.insert("grLang_semantics", null, values108)
                db.insert("grLang_semantics", null, values109)
                db.insert("grLang_semantics", null, values110)
                db.insert("grLang_semantics", null, values111)
                db.insert("grLang_semantics", null, values112)
                db.insert("grLang_semantics", null, values113)
                db.insert("grLang_semantics", null, values114)
                db.insert("grLang_semantics", null, values115)
                db.insert("grLang_semantics", null, values116)
                db.insert("grLang_semantics", null, values117)
                db.insert("grLang_semantics", null, values118)
                db.insert("grLang_semantics", null, values119)
                db.insert("grLang_semantics", null, values120)
            }
        } catch (e: SQLException) {
            Log.e(TAG, "Error inserting row: ${e.message}")

        }
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("drop table if exists grHistory_gr")
        db.execSQL("drop table if exists grHistory_en")
        db.execSQL("drop table if exists europeanHistory_gr")
        db.execSQL("drop table if exists europeanHistory_gr")
        db.execSQL("drop table if exists grlang_semantics")
        db.execSQL("drop table if exists grlang_proverb")
        db.execSQL("drop table if exists grlang_spell")
        onCreate(db)
    }
    @SuppressLint("Range")
    fun geteurDataen():ArrayList<WRQuestion>{
        val rwList = ArrayList<WRQuestion>()
        val db=this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM europeanHistory_en", null)
        if (cursor.moveToFirst()) {
            do {
                val id1 = cursor.getInt(cursor.getColumnIndex("id"))
                val question1 = cursor.getString(cursor.getColumnIndex("question"))
                val explanation1 = cursor.getString(cursor.getColumnIndex("explanation"))
                val optionOne1 = cursor.getString(cursor.getColumnIndex("optionOne"))
                val optionTwo1 = cursor.getString(cursor.getColumnIndex("optionTwo"))
                val correctAns1 = cursor.getInt(cursor.getColumnIndex("correctAns"))


                val myDataObject = WRQuestion(id1, question1,explanation1, optionOne1, optionTwo1, correctAns1)
                rwList.add(myDataObject)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()

        return rwList
    }
    @SuppressLint("Range")
    fun geteurDatagr():ArrayList<WRQuestion>{
        val rwList2 = ArrayList<WRQuestion>()
        val db=this.readableDatabase
        val cursor2 = db.rawQuery("SELECT * FROM europeanHistory_gr", null)
        if (cursor2.moveToFirst()) {
            do {
                val id2 = cursor2.getInt(cursor2.getColumnIndex("id"))
                val question2 = cursor2.getString(cursor2.getColumnIndex("question"))
                val explanation2 = cursor2.getString(cursor2.getColumnIndex("explanations"))
                val optionOne2 = cursor2.getString(cursor2.getColumnIndex("optionOne"))
                val optionTwo2 = cursor2.getString(cursor2.getColumnIndex("optionTwo"))
                val correctAns2 = cursor2.getInt(cursor2.getColumnIndex("correctAns"))


                val myDataObject2 = WRQuestion(id2, question2,explanation2, optionOne2, optionTwo2, correctAns2)
                rwList2.add(myDataObject2)
            } while (cursor2.moveToNext())
        }

        cursor2.close()
        db.close()

        return rwList2
    }
    @SuppressLint("Range")
    fun getgrDatagr():ArrayList<Question>{
        val rwList3 = ArrayList<Question>()
        val db=this.readableDatabase
        val cursor3 = db.rawQuery("SELECT * FROM grHistory_gr", null)
        if (cursor3.moveToFirst()) {
            do {
                val id3 = cursor3.getInt(cursor3.getColumnIndex("id"))
                val question3 = cursor3.getString(cursor3.getColumnIndex("question"))
                val optionOne3 = cursor3.getString(cursor3.getColumnIndex("optionOne"))
                val optionTwo3 = cursor3.getString(cursor3.getColumnIndex("optionTwo"))
                val optionThree3 = cursor3.getString(cursor3.getColumnIndexOrThrow("optionThree"))?.trim() ?: ""
                val optionFour3 = cursor3.getString(cursor3.getColumnIndexOrThrow("optionFour"))?.trim() ?: ""
                val optionFive3 = cursor3.getString(cursor3.getColumnIndexOrThrow("optionFive"))?.trim() ?: ""
                val correctAns3 = cursor3.getInt(cursor3.getColumnIndex("correctAns"))


                val myDataObject3 = Question(id3, question3, optionOne3, optionTwo3,optionThree3,optionFour3, optionFive3,correctAns3)
                rwList3.add(myDataObject3)
            } while (cursor3.moveToNext())
        }

        cursor3.close()
        db.close()

        return rwList3
    }
    @SuppressLint("Range")
    fun getgrDataen():ArrayList<Question>{
        val rwList4 = ArrayList<Question>()
        val db=this.readableDatabase
        val cursor4 = db.rawQuery("SELECT * FROM grHistory_en", null)
        if (cursor4.moveToFirst()) {
            do {
                val id4 = cursor4.getInt(cursor4.getColumnIndex("id"))
                val question4 = cursor4.getString(cursor4.getColumnIndex("question"))
                val optionOne4 = cursor4.getString(cursor4.getColumnIndex("optionOne"))
                val optionTwo4 = cursor4.getString(cursor4.getColumnIndex("optionTwo"))
                val optionTree4 = cursor4.getString(cursor4.getColumnIndexOrThrow("optionThree"))?.trim() ?: ""
                val optionFour4 = cursor4.getString(cursor4.getColumnIndexOrThrow("optionFour"))?.trim() ?: ""
                val optionFive4 = cursor4.getString(cursor4.getColumnIndexOrThrow("optionFive"))?.trim() ?: ""
                val correctAns4 = cursor4.getInt(cursor4.getColumnIndex("correctAns"))


                val myDataObject3 = Question(id4, question4, optionOne4, optionTwo4,optionTree4,optionFour4, optionFive4,correctAns4)
                rwList4.add(myDataObject3)
            } while (cursor4.moveToNext())
        }

        cursor4.close()
        db.close()

        return rwList4
    }

    fun loginOrRegister(username: String, password: String): Boolean {
        // Get a readable database
        val db = readableDatabase

        // Query the player table for a row with the given username
        val cursor = db.query(
            "player",
            arrayOf("u_name"),
            "u_name=? AND u_password=?",
            arrayOf(username,password),
            null,
            null,
            null
        )

        // If a row is found, the username already exists, so return true to log in
        if (cursor.moveToFirst()) {
            cursor.close()
            return true
        }

        // If no row is found, the username doesn't exist, so return false
        return false
    }
    fun register(username: String, password: String): Boolean {
        // Get a writable database
        val db = writableDatabase

        // Query the player table for a row with the given username
        val cursor = db.query(
            "player",
            arrayOf("u_name"),
            "u_name=?",
            arrayOf(username),
            null,
            null,
            null
        )

        // If a row is found, the username already exists, so return true to log in
        if (cursor.moveToFirst()) {
            cursor.close()
            return true
        }

        // If no row is found, insert a new row with the provided username and password
        val values = ContentValues().apply {
            put("u_name", username)
            put("u_password", password)
        }
        db.insert("player", null, values)

        // Return false to indicate that the user has been registered
        return false
    }
    @SuppressLint("Range")
    fun updateScore(username: String, password: String, newScore: Long) {
        // Get a writable database
        val db = writableDatabase

        // Check if the player already exists in the database with the given username and password
        val cursor = db.query(
            "player",
            arrayOf("u_score"),
            "u_name = ? AND u_password = ?",
            arrayOf(username, password),
            null,
            null,
            null
        )

        // If the player exists in the database and has a current score, compare it with the new score
        if (cursor.moveToFirst()) {
            val currentScore = cursor.getInt(cursor.getColumnIndex("u_score"))

            // If the new score is higher, update the score for the specified player
            if (newScore > currentScore) {
                val values = ContentValues().apply {
                    put("u_score", newScore)
                }
                db.update(
                    "player",
                    values,
                    "u_name = ? AND u_password = ?",
                    arrayOf(username, password)
                )
            }
        } else {
            // If the player does not exist in the database, insert a new row with the given username, password, and score
            val values = ContentValues().apply {
                put("u_name", username)
                put("u_password", password)
                put("u_score", newScore)
            }
            db.insert("player", null, values)
        }

        cursor.close()
    }
    @SuppressLint("Range")
    fun getgrLangproverb():ArrayList<greekLangB>{
        val rwList3 = ArrayList<greekLangB>()
        val db=this.readableDatabase
        val cursor3 = db.rawQuery("SELECT * FROM grLang_proverb", null)
        if (cursor3.moveToFirst()) {
            do {
                val id3 = cursor3.getInt(cursor3.getColumnIndex("id"))
                val question3 = cursor3.getString(cursor3.getColumnIndex("question"))
                val optionOne3 = cursor3.getString(cursor3.getColumnIndex("optionOne"))
                val optionTwo3 = cursor3.getString(cursor3.getColumnIndex("optionTwo"))
                val optionThree3 = cursor3.getString(cursor3.getColumnIndexOrThrow("optionThree"))?.trim() ?: ""
                val optionFour3 = cursor3.getString(cursor3.getColumnIndexOrThrow("optionFour"))?.trim() ?: ""
                val optionFive3 = cursor3.getString(cursor3.getColumnIndexOrThrow("optionFive"))?.trim() ?: ""
                val correctAns3 = cursor3.getInt(cursor3.getColumnIndex("correctAns"))


                val myDataObject3 = greekLangB(id3, question3, optionOne3, optionTwo3,optionThree3,optionFour3, optionFive3,correctAns3)
                rwList3.add(myDataObject3)
            } while (cursor3.moveToNext())
        }

        cursor3.close()
        db.close()

        return rwList3
    }
    @SuppressLint("Range")
    fun getgrLangspell():ArrayList<greekLangB>{
        val rwList3 = ArrayList<greekLangB>()
        val db=this.readableDatabase
        val cursor3 = db.rawQuery("SELECT * FROM grLang_spell", null)
        if (cursor3.moveToFirst()) {
            do {
                val id3 = cursor3.getInt(cursor3.getColumnIndex("id"))
                val question3 = cursor3.getString(cursor3.getColumnIndex("question"))
                val optionOne3 = cursor3.getString(cursor3.getColumnIndex("optionOne"))
                val optionTwo3 = cursor3.getString(cursor3.getColumnIndex("optionTwo"))
                val optionThree3 = cursor3.getString(cursor3.getColumnIndexOrThrow("optionThree"))?.trim() ?: ""
                val optionFour3 = cursor3.getString(cursor3.getColumnIndexOrThrow("optionFour"))?.trim() ?: ""
                val optionFive3 = cursor3.getString(cursor3.getColumnIndexOrThrow("optionFive"))?.trim() ?: ""
                val correctAns3 = cursor3.getInt(cursor3.getColumnIndex("correctAns"))


                val myDataObject3 = greekLangB(id3, question3, optionOne3, optionTwo3,optionThree3,optionFour3, optionFive3,correctAns3)
                rwList3.add(myDataObject3)
            } while (cursor3.moveToNext())
        }

        cursor3.close()
        db.close()

        return rwList3
    }
    @SuppressLint("Range")
    fun getgrLangsemantics():ArrayList<greekLangB>{
        val rwList3 = ArrayList<greekLangB>()
        val db=this.readableDatabase
        val cursor3 = db.rawQuery("SELECT * FROM grLang_semantics", null)
        if (cursor3.moveToFirst()) {
            do {
                val id3 = cursor3.getInt(cursor3.getColumnIndex("id"))
                val question3 = cursor3.getString(cursor3.getColumnIndex("question"))
                val optionOne3 = cursor3.getString(cursor3.getColumnIndex("optionOne"))
                val optionTwo3 = cursor3.getString(cursor3.getColumnIndex("optionTwo"))
                val optionThree3 = cursor3.getString(cursor3.getColumnIndexOrThrow("optionThree"))?.trim() ?: ""
                val optionFour3 = cursor3.getString(cursor3.getColumnIndexOrThrow("optionFour"))?.trim() ?: ""
                val optionFive3 = cursor3.getString(cursor3.getColumnIndexOrThrow("optionFive"))?.trim() ?: ""
                val correctAns3 = cursor3.getInt(cursor3.getColumnIndex("correctAns"))


                val myDataObject3 = greekLangB(id3, question3, optionOne3, optionTwo3,optionThree3,optionFour3, optionFive3,correctAns3)
                rwList3.add(myDataObject3)
            } while (cursor3.moveToNext())
        }

        cursor3.close()
        db.close()

        return rwList3
    }
    @SuppressLint("Range")
    fun playS_en(username: String, session: String): ArrayList<greekLangB> {
        val rwList3 = ArrayList<greekLangB>()
        val db = this.readableDatabase

        val sName = "matching_sName"
        val name = "matching_name"

        val whereClause = "sName = ? AND name = ?"
        val whereArgs = arrayOf(Consts.SNAME, Consts.USER_NAME)
        Log.d("sname is", "Retrieved data count: ${Consts.SNAME}")

        val cursor3 = db.query("create_new_en", null, whereClause, whereArgs, null, null, null)

        if (cursor3 != null && cursor3.count > 0) {
        if (cursor3.moveToFirst()) {
            do {
                val id3 = cursor3.getInt(cursor3.getColumnIndex("id"))
                val question3 = cursor3.getString(cursor3.getColumnIndex("question"))
                val optionOne3 = cursor3.getString(cursor3.getColumnIndex("optionOne"))
                val optionTwo3 = cursor3.getString(cursor3.getColumnIndex("optionTwo"))
                val optionThree3 =
                    cursor3.getString(cursor3.getColumnIndexOrThrow("optionThree"))?.trim() ?: ""
                val optionFour3 =
                    cursor3.getString(cursor3.getColumnIndexOrThrow("optionFour"))?.trim() ?: ""
                val optionFive3 =
                    cursor3.getString(cursor3.getColumnIndexOrThrow("optionFive"))?.trim() ?: ""
                val correctAns3 = cursor3.getInt(cursor3.getColumnIndex("correctAns"))

                val myDataObject3 = greekLangB(
                    id3,
                    question3,
                    optionOne3,
                    optionTwo3,
                    optionThree3,
                    optionFour3,
                    optionFive3,
                    correctAns3
                )
                rwList3.add(myDataObject3)
            } while (cursor3.moveToNext())
        }}

        cursor3.close()
        db.close()

        // Debug logging
        Log.d("Database", "Retrieved data count: ${rwList3.size}")
        rwList3.forEach { dataObject ->
            Log.d("Database", "Data Object: $dataObject")
        }

        return rwList3
    }

    @SuppressLint("Range")
    fun playS_gr(username: String,session: String):ArrayList<greekLangB> {
        val rwList3 = ArrayList<greekLangB>()
        val db = this.readableDatabase
        val cursor3 = db.rawQuery("SELECT * FROM create_new_gr WHERE name=? AND sName=?", arrayOf(username,session))
        if (cursor3.moveToFirst()) {
            do {
                val id3 = cursor3.getInt(cursor3.getColumnIndex("id"))
                val question3 = cursor3.getString(cursor3.getColumnIndex("question"))
                val optionOne3 = cursor3.getString(cursor3.getColumnIndex("optionOne"))
                val optionTwo3 = cursor3.getString(cursor3.getColumnIndex("optionTwo"))
                val optionThree3 =
                    cursor3.getString(cursor3.getColumnIndexOrThrow("optionThree"))?.trim() ?: ""
                val optionFour3 =
                    cursor3.getString(cursor3.getColumnIndexOrThrow("optionFour"))?.trim() ?: ""
                val optionFive3 =
                    cursor3.getString(cursor3.getColumnIndexOrThrow("optionFive"))?.trim() ?: ""
                val correctAns3 = cursor3.getInt(cursor3.getColumnIndex("correctAns"))

                val myDataObject3 = greekLangB(
                    id3,
                    question3,
                    optionOne3,
                    optionTwo3,
                    optionThree3,
                    optionFour3,
                    optionFive3,
                    correctAns3
                )
                rwList3.add(myDataObject3)
            } while (cursor3.moveToNext())
        }

        cursor3.close()
        db.close()

        return rwList3
    }

    @SuppressLint("Range")
    fun updateScoreEu_en(username: String, password: String, newScore: Long) {
        // Get a writable database
        val db = writableDatabase

        // Check if the player already exists in the database with the given username and password
        val cursor = db.query(
            "playerEuen",
            arrayOf("u_score"),
            "u_name = ? AND u_password = ?",
            arrayOf(username, password),
            null,
            null,
            null
        )

        // If the player exists in the database and has a current score, compare it with the new score
        if (cursor.moveToFirst()) {
            val currentScore = cursor.getInt(cursor.getColumnIndex("u_score"))

            // If the new score is higher, update the score for the specified player
            if (newScore > currentScore) {
                val values = ContentValues().apply {
                    put("u_score", newScore)
                }
                db.update(
                    "playerEuen",
                    values,
                    "u_name = ? AND u_password = ?",
                    arrayOf(username, password)
                )
            }
        } else {
            // If the player does not exist in the database, insert a new row with the given username, password, and score
            val values = ContentValues().apply {
                put("u_name", username)
                put("u_password", password)
                put("u_score", newScore)
            }
            db.insert("playerEuen", null, values)
        }

        cursor.close()
    }
    @SuppressLint("Range")
    fun updateScoreEu_gr(username: String, password: String, newScore: Long) {
        // Get a writable database
        val db = writableDatabase

        // Check if the player already exists in the database with the given username and password
        val cursor = db.query(
            "playerEugr",
            arrayOf("u_score"),
            "u_name = ? AND u_password = ?",
            arrayOf(username, password),
            null,
            null,
            null
        )

        // If the player exists in the database and has a current score, compare it with the new score
        if (cursor.moveToFirst()) {
            val currentScore = cursor.getInt(cursor.getColumnIndex("u_score"))

            // If the new score is higher, update the score for the specified player
            if (newScore > currentScore) {
                val values = ContentValues().apply {
                    put("u_score", newScore)
                }
                db.update(
                    "playerEugr",
                    values,
                    "u_name = ? AND u_password = ?",
                    arrayOf(username, password)
                )
            }
        } else {
            // If the player does not exist in the database, insert a new row with the given username, password, and score
            val values = ContentValues().apply {
                put("u_name", username)
                put("u_password", password)
                put("u_score", newScore)
            }
            db.insert("playerEugr", null, values)
        }

        cursor.close()
    }
    @SuppressLint("Range")
    fun updateScoreGr_gr(username: String, password: String, newScore: Long) {
        // Get a writable database
        val db = writableDatabase

        // Check if the player already exists in the database with the given username and password
        val cursor = db.query(
            "playerGrGr",
            arrayOf("u_score"),
            "u_name = ? AND u_password = ?",
            arrayOf(username, password),
            null,
            null,
            null
        )

        // If the player exists in the database and has a current score, compare it with the new score
        if (cursor.moveToFirst()) {
            val currentScore = cursor.getInt(cursor.getColumnIndex("u_score"))

            // If the new score is higher, update the score for the specified player
            if (newScore > currentScore) {
                val values = ContentValues().apply {
                    put("u_score", newScore)
                }
                db.update(
                    "playerGrGr",
                    values,
                    "u_name = ? AND u_password = ?",
                    arrayOf(username, password)
                )
            }
        } else {
            // If the player does not exist in the database, insert a new row with the given username, password, and score
            val values = ContentValues().apply {
                put("u_name", username)
                put("u_password", password)
                put("u_score", newScore)
            }
            db.insert("playerGrGr", null, values)
        }

        cursor.close()
    }
    @SuppressLint("Range")
    fun updateScoreGr_en(username: String, password: String, newScore: Long) {
        // Get a writable database
        val db = writableDatabase

        // Check if the player already exists in the database with the given username and password
        val cursor = db.query(
            "playerGrEn",
            arrayOf("u_score"),
            "u_name = ? AND u_password = ?",
            arrayOf(username, password),
            null,
            null,
            null
        )

        // If the player exists in the database and has a current score, compare it with the new score
        if (cursor.moveToFirst()) {
            val currentScore = cursor.getInt(cursor.getColumnIndex("u_score"))

            // If the new score is higher, update the score for the specified player
            if (newScore > currentScore) {
                val values = ContentValues().apply {
                    put("u_score", newScore)
                }
                db.update(
                    "playerGrEn",
                    values,
                    "u_name = ? AND u_password = ?",
                    arrayOf(username, password)
                )
            }
        } else {
            // If the player does not exist in the database, insert a new row with the given username, password, and score
            val values = ContentValues().apply {
                put("u_name", username)
                put("u_password", password)
                put("u_score", newScore)
            }
            db.insert("playerGrEn", null, values)
        }

        cursor.close()
    }
    @SuppressLint("Range")
    fun updateScoreGrLang(username: String, password: String, newScore: Long) {
        // Get a writable database
        val db = writableDatabase

        // Check if the player already exists in the database with the given username and password
        val cursor = db.query(
            "playerGrlang",
            arrayOf("u_score"),
            "u_name = ? AND u_password = ?",
            arrayOf(username, password),
            null,
            null,
            null
        )

        // If the player exists in the database and has a current score, compare it with the new score
        if (cursor.moveToFirst()) {
            val currentScore = cursor.getInt(cursor.getColumnIndex("u_score"))

            // If the new score is higher, update the score for the specified player
            if (newScore > currentScore) {
                val values = ContentValues().apply {
                    put("u_score", newScore)
                }
                db.update(
                    "playerGrLang",
                    values,
                    "u_name = ? AND u_password = ?",
                    arrayOf(username, password)
                )
            }
        } else {
            // If the player does not exist in the database, insert a new row with the given username, password, and score
            val values = ContentValues().apply {
                put("u_name", username)
                put("u_password", password)
                put("u_score", newScore)
            }
            db.insert("playerGrLang", null, values)
        }

        cursor.close()
    }
}
