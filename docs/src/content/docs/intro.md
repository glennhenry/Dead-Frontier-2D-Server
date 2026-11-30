---
title: Intro
slug: index
description: Intro
---

### Intro

DF2D is a ~2009 flash game that utilizes old ActionScript version (lower than 3). It uses patterns like:

- `play()`
- `gotoAndPlay()`
- `LoadVars()` which is like URLLoader that makes a request to the server.
- Using `_root` variables which is initailized from `LoadVars` or flashvars.
- Flashvars are directly accessed like local variables.

It revolves around sequential frames: begins with Frame 1, continue to Frame 2, and so on.

#### LoadVars

The load vars is very important aspect where server response must conform according to the ActionScript client's expectation.

- The client creates a variable with `LoadVars()`.
- The variable has the method `sendAndLoad` which attempts to make a POST request to the given URL, potentially supplying variables.
- The variable has a callback listener of the server's response.
- The server response is accessed like an object e.g.:

```as3
var globalData = new LoadVars();
globalData.sendAndLoad(...)
globalData.onLoad(...) {...
    globalData.weapon // access
}
```

- This means the client expects the variable `weapon` from the server's response.

The server response variables in the format of each variables separated by `&` with their values separated by `=`.

```
&variable1=value1&variable2=value2
```

This can be responded by server as plain text directly.

### Flow

- The game prerequisite some flashvars such as username, password, and some others.
- When the game is first loaded, frame 1 starts. The game call `LoadVars()` to load `server.txt`. This `server.txt` contains information about the server, such as server URL, cdn URL, IP, and socket port.
- `get_values.php` request is sent, requesting users data. It requests data like `df_cash`, `df_minioutpost`, `df_positionx`, and many more.
- `password_check.php` is posted to check password. A successfull response must be `&stamp=1`.
- `dfdata/get_allstats.php` is posted to get the game data.
- `hunger.php` and response must be `&hunger_connection_good=1`.
- `doubledanger.php` and response must be `&doubledanger_connection_good=1`
- The game starts. Player can choose single or multiplayer.

### Singleplayer

The singleplayer option starts the game in single player which does not need server networking. It should download some assets like `weapon_image.swf` and `armour_image.swf` which are assets of weapon and armours.

However, in our case, the game crash directly without any reasons.

We don't know whether we made a mistake in our previous responses or it's just the game behavior.

### Multiplayer

The multiplayer option requires server networking. DF2D used SmartFox client and server for networking. A server implementation must implements SmartFox requests from client for the game.
