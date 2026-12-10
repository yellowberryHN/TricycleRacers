Function emitterdeleteall%()
    Local local0.emitter
    For local0 = Each emitter
        emitterdelete(local0)
    Next
    Return $00
End Function
