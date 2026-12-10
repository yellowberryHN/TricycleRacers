Dialect "secure"

Function EntryPoint%()
    apptitle("Tricycle Racers CE", "")
    hidepointer()
    Dim playerkey%($01, $04)
    Dim playercontrol%($01)
    alphamousepointerhide = $00
    Dim scancodename$($ED)
    scancodename($01) = "Esc"
    scancodename($02) = "1"
    scancodename($03) = "2"
    scancodename($04) = "3"
    scancodename($05) = "4"
    scancodename($06) = "5"
    scancodename($07) = "6"
    scancodename($08) = "7"
    scancodename($09) = "8"
    scancodename($0A) = "9"
    scancodename($0B) = "0"
    scancodename($0C) = "-"
    scancodename($0D) = "="
    scancodename($0E) = "Backspace"
    scancodename($0F) = "Tab"
    scancodename($10) = "Q"
    scancodename($11) = "W"
    scancodename($12) = "E"
    scancodename($13) = "R"
    scancodename($14) = "T"
    scancodename($15) = "Y"
    scancodename($16) = "U"
    scancodename($17) = "I"
    scancodename($18) = "O"
    scancodename($19) = "P"
    scancodename($1A) = "["
    scancodename($1B) = "]"
    scancodename($1C) = "Return"
    scancodename($1D) = "L Ctrl"
    scancodename($1E) = "A"
    scancodename($1F) = "S"
    scancodename($20) = "D"
    scancodename($21) = "F"
    scancodename($22) = "G"
    scancodename($23) = "H"
    scancodename($24) = "J"
    scancodename($25) = "K"
    scancodename($26) = "L"
    scancodename($27) = ";"
    scancodename($28) = "'"
    scancodename($29) = " "
    scancodename($2A) = "L Shift"
    scancodename($2B) = "\"
    scancodename($2C) = "Z"
    scancodename($2D) = "X"
    scancodename($2E) = "C"
    scancodename($2F) = "V"
    scancodename($30) = "B"
    scancodename($31) = "N"
    scancodename($32) = "M"
    scancodename($33) = ","
    scancodename($34) = "."
    scancodename($35) = "/"
    scancodename($36) = "R Shift"
    scancodename($37) = "*"
    scancodename($38) = "L Alt"
    scancodename($39) = "Space"
    scancodename($3A) = "Capital"
    scancodename($3B) = "F1"
    scancodename($3C) = "F2"
    scancodename($3D) = "F3"
    scancodename($3E) = "F4"
    scancodename($3F) = "F5"
    scancodename($40) = "F6"
    scancodename($41) = "F7"
    scancodename($42) = "F8"
    scancodename($43) = "F9"
    scancodename($44) = "F10"
    scancodename($45) = "NumLock"
    scancodename($46) = "Scroll Lock"
    scancodename($47) = "N 7"
    scancodename($48) = "N 8"
    scancodename($49) = "N 9"
    scancodename($4A) = "-"
    scancodename($4B) = "N 4"
    scancodename($4C) = "N 5"
    scancodename($4D) = "N 6"
    scancodename($4E) = "+"
    scancodename($4F) = "N 1"
    scancodename($50) = "N 2"
    scancodename($51) = "N 3"
    scancodename($52) = "N 0"
    scancodename($53) = "."
    scancodename($56) = "<"
    scancodename($57) = "F11"
    scancodename($58) = "F12"
    scancodename($64) = "F13"
    scancodename($65) = "F14"
    scancodename($66) = "F15"
    scancodename($70) = "Kana"
    scancodename($73) = "ABNT_C1"
    scancodename($79) = "Convert"
    scancodename($7B) = "NoConvert"
    scancodename($7D) = "Yen"
    scancodename($7E) = "ABNT_C2"
    scancodename($8D) = "="
    scancodename($90) = "PrevTrack"
    scancodename($91) = "AT"
    scancodename($92) = ":"
    scancodename($93) = "_"
    scancodename($94) = "Kanji"
    scancodename($95) = "Stop"
    scancodename($96) = "AX"
    scancodename($97) = "Unlabeled"
    scancodename($99) = "Next track"
    scancodename($9C) = "Enter"
    scancodename($9D) = "R Ctrl"
    scancodename($A0) = "Mute"
    scancodename($A1) = "Calculator"
    scancodename($A2) = "Play/Pause"
    scancodename($A4) = "Media Stop"
    scancodename($AE) = "Volume Down"
    scancodename($B0) = "Volume Up"
    scancodename($B2) = "Web Home"
    scancodename($B3) = ","
    scancodename($B5) = "/"
    scancodename($B7) = "SysReq"
    scancodename($B8) = "R Alt"
    scancodename($C5) = "Pause"
    scancodename($C7) = "Home"
    scancodename($C8) = "Up"
    scancodename($C9) = "Page Up"
    scancodename($CB) = "Left"
    scancodename($CD) = "Right"
    scancodename($CF) = "End"
    scancodename($D0) = "Down"
    scancodename($D1) = "Next"
    scancodename($D2) = "Insert"
    scancodename($D3) = "Delete"
    scancodename($DB) = "Left Windows"
    scancodename($DC) = "Right Windows"
    scancodename($DD) = "Apps"
    scancodename($DE) = "Power"
    scancodename($DF) = "Sleep"
    scancodename($E3) = "Wake"
    scancodename($E5) = "Web Search"
    scancodename($E6) = "Web Favorites"
    scancodename($E7) = "Web Refresh"
    scancodename($E8) = "Web Stop"
    scancodename($E9) = "Web Forward"
    scancodename($EA) = "Web Back"
    scancodename($EB) = "My Computer"
    scancodename($EC) = "Mail"
    scancodename($ED) = "Media Select"
    Dim languagetext$($64, $01)
    fadecomplete = $01
    Dim gamepowerup.alphagadget($02)
    Dim startlightcube%($03)
    Dim startlight%($02)
    Dim gamesound%($0A)
    Dim poweruptemplate%($14)
    Dim poweruptexture%($14)
    Dim poweruptexturegui%($1E)
    Dim powerupemittertype.emittertype($02)
    Dim powerupname$($32)
    Dim worldheight#($FF, $FF)
    Dim worldambientcolor%($09, $02)
    Dim worldlightcolor%($09, $02)
    Dim worldcyclelightalpha#($09)
    Dim playerheadtexture%($0A)
    Dim playerbodytexture%($0A)
    Dim playercharacterr%($0A)
    Dim playercharacterg%($0A)
    Dim playercharacterb%($0A)
    Dim playertriketexture%($00)
    menucustomlaps = $05
    Dim weaponentity%($64)
    Dim weapontexture%($64)
    Dim weaponemittertype.emittertype($64)
    Dim objecttexture%($0A)
    Dim objectmesh%($0A)
    Dim objectsurface%($0A)
    Dim objectpreview%($0A)
    Dim obj%($0A)
    Dim treetexture%($0A)
    Dim treeleaftexture%($0A)
    Dim tracklight%($09)
    Dim tracklightpos#($09, $03)
    Dim tracklighttexture%($09)
    Dim particlequad%($00)
    Dim particlequadassigned%($00)
    Dim lightdirectx%($06)
    seedrnd(millisecs())
    ; TODO: framerate config and proper delta time
    gamefps = $32
    screenmodenew()
    languagenew("Language\0")
    collisions($02, $01, $02, $02)
    collisions($02, $03, $02, $02)
    collisions($02, $04, $02, $02)
    loadingscreen()
    music = loadsound("sounds\music.ogg")
    loopsound(music)
    Repeat
        Select menunew()
            Case $00
                end()
            Case $01
                editornew()
            Case $02
                gamenew($00)
            Case $03
                gamenew($01)
        End Select
    Forever
End Function
