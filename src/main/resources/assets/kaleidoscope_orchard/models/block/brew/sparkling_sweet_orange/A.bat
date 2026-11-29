@echo off
SetLocal ENABLEDELAYEDEXPANSION
FOR %%a in (*) do (
    set "name=%%a"
    set "name=!name:count=!"
    set "name=!name:AAAAA=AAAAA!"
    if not "%%a"=="!name!" (
        ren "%%a" "!name!"
    )
)
exit