# Mocap Plus - Figura

Actors in mocap recordings wear the [Figura](https://modrinth.com/mod/figura) avatar of the recorded player, including its pings. Old recordings need to be redone.

- `show_avatars`: Actors wear the avatar. Disable it to play them with their normal skin

Needs [Mocap Plus](https://modrinth.com/mod/mocap-plus) 1.5.4 or newer. Needed on the server and for every player who wants to see the avatars. Figura is only for the players, NeoForge servers crash with it. The avatar has to be uploaded to Figura, otherwise only its owner sees it on actors.

## Building

Put the Mocap Plus and Figura jars in `libs/fabric` and `libs/neoforge`, the luaj libraries from inside of Figura in `libs/nested` and run `gradlew build`. Each Minecraft version is on its own branch.
