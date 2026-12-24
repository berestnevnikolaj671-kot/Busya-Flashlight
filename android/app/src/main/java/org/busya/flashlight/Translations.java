package org.busya.flashlight;

/**
 * Exact translations for all 31 languages from Busya™ Flashlight,
 * plus RTL layout metadata.
 */
public final class Translations {
    public static final class Lang {
        public final String code;
        public final String label;
        public final String on;
        public final String off;
        public final String err;
        public final String addWidget;
        public final boolean rtl;

        public Lang(String code, String label, String on, String off, String err, String addWidget, boolean rtl) {
            this.code = code;
            this.label = label;
            this.on = on;
            this.off = off;
            this.err = err;
            this.addWidget = addWidget;
            this.rtl = rtl;
        }
    }

    public static final Lang[] ALL = new Lang[]{
        new Lang("ru", "🇷🇺 Русский", "ВКЛЮЧИТЬ", "ВЫКЛЮЧИТЬ", "Ошибка доступа или нет фонарика", "Добавить виджет", false),
        new Lang("en", "🇬🇧 English", "TURN ON", "TURN OFF", "Camera access denied or no torch", "Add widget", false),
        new Lang("zh", "🇨🇳 中文", "打开", "关闭", "无法访问相机或无手电筒", "添加小组件", false),
        new Lang("de", "🇩🇪 Deutsch", "EINSCHALTEN", "AUSSCHALTEN", "Kamera verweigert oder keine Taschenlampe", "Widget hinzufügen", false),
        new Lang("cs", "🇨🇿 Čeština", "ZAPNOUT", "VYPNOUT", "Přístup k fotoaparátu odepřen", "Přidat widget", false),
        new Lang("da", "🇩🇰 Dansk", "TÆND", "SLUK", "Kameraadgang nægtet", "Tilføj widget", false),
        new Lang("es", "🇪🇸 Español", "ENCENDER", "APAGAR", "Acceso denegado o sin linterna", "Añadir widget", false),
        new Lang("fr", "🇫🇷 Français", "ALLUMER", "ÉTEINDRE", "Accès caméra refusé", "Ajouter le widget", false),
        new Lang("be", "🇧🇾 Беларуская", "УКЛЮЧЫЦЬ", "ВЫКЛЮЧЫЦЬ", "Памылка доступу або няма ліхтарыка", "Дадаць віджэт", false),
        new Lang("no", "🇧🇻 Norsk", "SLÅ PÅ", "SLÅ AV", "Kameratilgang nektet", "Legg til widget", false),
        new Lang("bg", "🇧🇬 Български", "ВКЛЮЧИ", "ИЗКЛЮЧИ", "Грешка при достъпа до камерата", "Добави уиджет", false),
        new Lang("fi", "🇫🇮 Suomi", "PÄÄLLE", "POIS PÄÄLTÄ", "Kameraa ei voida käyttää", "Lisää widget", false),
        new Lang("fo", "🇫🇴 Føroyskt", "TENDRA", "SLØKK", "Atgongd til myndatól noktað", "Legg widget afturat", false),
        new Lang("ka", "🇬🇪 ქართული", "ჩართვა", "გამორთვა", "კამერასთან წვდომა უარყოფილია", "ვიჯეტის დამატება", false),
        new Lang("el", "🇬🇷 Ελληνικά", "ΕΝΕΡΓΟΠΟΙΗΣΗ", "ΑΠΕΝΕΡΓΟΠΟΙΗΣΗ", "Δεν υπάρχει πρόσβαση", "Προσθήκη widget", false),
        new Lang("hr", "🇭🇷 Hrvatski", "UKLJUČI", "ISKLJUČI", "Zabranjen pristup kameri", "Dodaj widget", false),
        new Lang("he", "🇮🇱 עברית", "הפעל", "כבה", "גישה למצלמה נדחתה", "הוסף ווידג'ט", true),
        new Lang("it", "🇮🇹 Italiano", "ACCENDI", "SPEGNI", "Accesso fotocamera negato", "Aggiungi widget", false),
        new Lang("ga", "🇮🇪 Gaeilge", "CAS AIR", "CAS AS", "Ceamara diúltaithe", "Cuir giuirléid leis", false),
        new Lang("ja", "🇯🇵 日本語", "オン", "オフ", "カメラへのアクセスが拒否されました", "ウィジェットを追加", false),
        new Lang("mk", "🇲🇰 Македонски", "ВКЛУЧИ", "ИСКЛУЧИ", "Нема пристап до камера", "Додај виџет", false),
        new Lang("nl", "🇳🇱 Nederlands", "INSCHAKELEN", "UITSCHAKELEN", "Cameratoegang geweigerd", "Widget toevoegen", false),
        new Lang("sr", "🇷🇸 Српски", "УКЉУЧИ", "ИСКЉУЧИ", "Грешка камере", "Додај виџет", false),
        new Lang("sl", "🇸🇮 Slovenščina", "VKLOPI", "IZKLOPI", "Kamera ni na voljo", "Dodaj pripomoček", false),
        new Lang("sk", "🇸🇰 Slovenčina", "ZAPNÚŤ", "VYPNÚŤ", "Prístup k fotoaparátu odopretý", "Pridať widget", false),
        new Lang("sv", "🇸🇪 Svenska", "SLÅ PÅ", "STÄNG AV", "Kameraåtkomst nekad", "Lägg till widget", false),
        new Lang("ar", "🇸🇦 العربية", "تشغيل", "إيقاف", "تم رفض الوصول للكاميرا", "إضافة أداة", true),
        new Lang("uk", "🇺🇦 Українська", "УВІМКНУТИ", "ВИМКНУТИ", "Помилка доступу до камери", "Додати віджет", false),
        new Lang("uz", "🇺🇿 O'zbek", "YOQISH", "O'CHIRISH", "Kameraga ruxsat yo'q", "Vidjet qo'shish", false),
        new Lang("cy", "🏴󠁧󠁢󠁷󠁬󠁳󠁿 Cymraeg", "YMLAEN", "I FFWRDD", "Gwrthodwyd mynediad", "Ychwanegu teclyn", false),
        new Lang("gd", "🏴󠁧󠁢󠁳󠁣󠁴󠁿 Gàidhlig", "TIONNDAIDH AIR", "TIONNDAIDH DHETH", "Gun chothrom air camara", "Cuir widget ris", false),
    };

    private Translations() {}

    public static Lang byCode(String code) {
        if (code != null) {
            for (Lang l : ALL) {
                if (l.code.equals(code)) return l;
            }
        }
        return ALL[0];
    }

    public static int indexOf(String code) {
        if (code != null) {
            for (int i = 0; i < ALL.length; i++) {
                if (ALL[i].code.equals(code)) return i;
            }
        }
        return 0;
    }

    public static String[] labels() {
        String[] out = new String[ALL.length];
        for (int i = 0; i < ALL.length; i++) {
            out[i] = ALL[i].label;
        }
        return out;
    }
}
