# 📱 FragmentTest — Android Fragments Lab

Application Android réalisée dans le cadre d'un lab de programmation mobile.  
Elle illustre l'utilisation des **fragments dynamiques**, la navigation avec `FragmentManager`, et la gestion des événements dans les fragments.

---

analyste:chemrari maroua

---

## 🎯 Objectifs du lab

- Créer et utiliser des **fragments dynamiques** dans une activité
- Naviguer entre plusieurs fragments avec **FragmentManager**
- Gérer les **événements et états** dans les fragments (clics, SeekBar, etc.)
- Comprendre le **cycle de vie** d'un fragment

---

## 📸 Aperçu de l'application

| Fragment 1 | Fragment 2 |
|---|---|
| Texte + bouton qui change le message | SeekBar avec valeur en temps réel |

---

## 🗂️ Structure du projet

```
FragmentTest/
├── app/src/main/
│   ├── java/com/example/fragmenttest/
│   │   ├── MainActivity.java       ← Navigation entre fragments
│   │   ├── FragmentOne.java        ← Fragment 1 : bouton + texte
│   │   └── FragmentTwo.java        ← Fragment 2 : SeekBar
│   └── res/layout/
│       ├── activity_main.xml       ← Layout principal + FrameLayout
│       ├── fragment_one.xml        ← Layout Fragment 1
│       └── fragment_two.xml        ← Layout Fragment 2
```

---

## ⚙️ Fonctionnement

### Fragment 1
- Affiche le texte **"Fragment One"** au démarrage
- Un clic sur le bouton change le texte en **"Bonjour depuis Fragment 1 !"**

### Fragment 2
- Contient une **SeekBar** (slider de 0 à 100)
- Le texte se met à jour en temps réel : **"Valeur : n"**

### Navigation
- Deux boutons en haut de l'écran permettent de basculer entre Fragment 1 et Fragment 2
- Le `FragmentManager` utilise `replace()` pour charger le fragment dans le `FrameLayout`

---

## 🧠 Concepts clés

### `FragmentManager` et `FragmentTransaction`

```java
FragmentManager fm = getSupportFragmentManager();
FragmentTransaction ft = fm.beginTransaction();
ft.replace(R.id.fragment_container, fragment);
ft.commit();
```

> `replace()` sans `addToBackStack()` = remplacement direct et propre du fragment affiché.

### `onCreateView` dans un Fragment

```java
@Override
public View onCreateView(LayoutInflater inflater, ViewGroup container,
                         Bundle savedInstanceState) {
    View view = inflater.inflate(R.layout.fragment_one, container, false);
    // Accès aux vues du fragment via view.findViewById(...)
    return view;
}
```

### SeekBar en temps réel

```java
seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
    @Override
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        tvValue.setText("Valeur : " + progress);
    }
    @Override public void onStartTrackingTouch(SeekBar seekBar) {}
    @Override public void onStopTrackingTouch(SeekBar seekBar) {}
});
```

---

## 🛠️ Technologies utilisées

- **Langage** : Java
- **IDE** : Android Studio
- **SDK minimum** : API 24 (Android 7.0)
- **Librairie** : AndroidX Fragment `1.6.2`

---

## 🚀 Lancer le projet

1. Clone le repo :
   ```bash
   git clone https://github.com/TON_USERNAME/FragmentTest.git
   ```
2. Ouvre le projet dans **Android Studio**
3. Lance l'app sur un émulateur ou un appareil physique avec ▶️

---

## 👨‍💻 Auteur

Réalisé dans le cadre d'un lab de programmation mobile.
