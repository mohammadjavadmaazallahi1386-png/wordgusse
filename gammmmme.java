import java.util.*;

public class WordGuessGame {
    private static Scanner scanner = new Scanner(System.in);
    private static int score = 0;
    private static String playerName;
    
    // لیست کلمات برای بازی
    private static String[] words = {
        "برنامه", "کامپیوتر", "الگوریتم", "شی‌گرایی", "اینترفیس",
        "کلاس", "متد", "وراثت", "چندریختی", "آرایه",
        "رشته", "عددی", "منطقی", "حلقه", "شرط",
        "جاوا", "پایتون", "سی‌پلاس", "اندروید", "وب"
    };
    
    public static void main(String[] args) {
        System.out.println("=== بازی حدس کلمه ===");
        System.out.println("به بازی حدس کلمه خوش آمدید!");
        
        System.out.print("لطفا نام خود را وارد کنید: ");
        playerName = scanner.nextLine();
        
        boolean continuePlaying = true;
        
        while (continuePlaying) {
            displayMenu();
            int choice = getValidChoice(1, 3);
            
            switch (choice) {
                case 1:
                    playGame();
                    break;
                case 2:
                    showScore();
                    break;
                case 3:
                    continuePlaying = false;
                    System.out.println("از بازی با ما متشکریم، " + playerName + "!");
                    break;
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n=== منوی اصلی ===");
        System.out.println("1. شروع بازی جدید");
        System.out.println("2. مشاهده امتیاز");
        System.out.println("3. خروج");
        System.out.print("لطفا گزینه مورد نظر را انتخاب کنید (1-3): ");
    }
    
    private static int getValidChoice(int min, int max) {
        int choice = -1;
        while (true) {
            try {
                choice = Integer.parseInt(scanner.nextLine());
                if (choice >= min && choice <= max) {
                    break;
                } else {
                    System.out.print("لطفا عددی بین " + min + " و " + max + " وارد کنید: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("ورودی نامعتبر! لطفا یک عدد وارد کنید: ");
            }
        }
        return choice;
    }
    
    private static void playGame() {
        System.out.println("\n=== شروع بازی حدس کلمه ===");
        System.out.println("در این بازی باید کلمه مورد نظر را با توجه به سرنخ‌ها حدس بزنید.");
        System.out.println("هر کلمه صحیح 10 امتیاز دارد.");
        
        int rounds = 3;
        int roundScore = 0;
        
        // انتخاب تصادفی کلمات
        List<String> selectedWords = selectRandomWords(rounds);
        
        for (int i = 0; i < rounds; i++) {
            String word = selectedWords.get(i);
            String hint = generateHint(word);
            
            System.out.println("\n--- دور " + (i+1) + " از " + rounds + " ---");
            System.out.println("سرنخ: " + hint);
            System.out.print("حدس شما: ");
            
            String guess = scanner.nextLine();
            
            if (guess.equalsIgnoreCase(word)) {
                System.out.println("✅ آفرین! درست حدس زدید.");
                roundScore += 10;
            } else {
                System.out.println("❌ متاسفانه اشتباه حدس زدید.");
                System.out.println("کلمه صحیح: " + word);
            }
        }
        
        score += roundScore;
        System.out.println("\n🎯 امتیاز این دور: " + roundScore);
        System.out.println("💰 امتیاز کل شما: " + score);
        
        // نمایش سطح
        int level = 1 + (score / 50);
        System.out.println("📊 سطح شما: " + level);
    }
    
    private static void showScore() {
        System.out.println("\n=== وضعیت بازیکن ===");
        System.out.println("نام: " + playerName);
        System.out.println("امتیاز کل: " + score);
        int level = 1 + (score / 50);
        System.out.println("سطح: " + level);
        System.out.println("==================");
    }
    
    private static List<String> selectRandomWords(int count) {
        List<String> selected = new ArrayList<>();
        List<String> wordList = new ArrayList<>(Arrays.asList(words));
        
        // تصادفی کردن لیست کلمات
        Collections.shuffle(wordList);
        
        // انتخاب تعداد مورد نیاز
        for (int i = 0; i < Math.min(count, wordList.size()); i++) {
            selected.add(wordList.get(i));
        }
        
        return selected;
    }
    
    private static String generateHint(String word) {
        // روش 1: نمایش حروف با فاصله
        StringBuilder hint = new StringBuilder();
        for (int i = 0; i < word.length(); i++) {
            hint.append(word.charAt(i)).append(" ");
        }
        return hint.toString().trim();
    }
    
    // روش جایگزین برای ایجاد سرنخ پیچیده‌تر
    private static String generateComplexHint(String word) {
        Random random = new Random();
        int hintType = random.nextInt(3);
        
        switch (hintType) {
            case 0:
                // نمایش حروف اول و آخر
                if (word.length() > 2) {
                    return word.charAt(0) + " ... " + word.charAt(word.length() - 1);
                } else {
                    return word.charAt(0) + " " + word.charAt(1);
                }
                
            case 1:
                // نمایش جایگاه حروف
                StringBuilder hint = new StringBuilder();
                for (int i = 0; i < word.length(); i++) {
                    if (i % 2 == 0) {
                        hint.append(word.charAt(i)).append(" ");
                    } else {
                        hint.append("_ ");
                    }
                }
                return hint.toString().trim();
                
            case 2:
                // نمایش تعداد حروف
                return "کلمه " + word.length() + " حرفی است";
                
            default:
                return word;
        }
    }
}