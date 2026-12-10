Function menudefaultoptions%()
    gamevolume = 1.0
    playerkey($00, $00) = $C8
    playerkey($00, $01) = $CD
    playerkey($00, $02) = $D0
    playerkey($00, $03) = $CB
    playerkey($00, $04) = $9D
    playerkey($01, $00) = $11
    playerkey($01, $01) = $20
    playerkey($01, $02) = $1F
    playerkey($01, $03) = $1E
    playerkey($01, $04) = $1D
    playercontrol($00) = $00
    playercontrol($01) = $00
    Return $00
End Function
