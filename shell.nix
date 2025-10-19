{ pkgs ? import <nixpkgs> {} }:

pkgs.mkShell {
  buildInputs = with pkgs; [
    maven
    jdk17
  ];
  
  shellHook = ''
    export JAVA_HOME=${pkgs.jdk17}/lib/openjdk
    zsh
  '';
}
