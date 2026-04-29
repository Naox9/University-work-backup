#include <thread>
#include <mutex>
#include <random>
#include <vector>
#include <condition_variable>
#include "scd.h"

using namespace std;
using namespace scd;

//**********************************************************************
// Variables globales

const unsigned
   num_items = 40,     // número total de items
   tam_vec = 10,        // tamaño del bufer
   np = 2,            
   nc = 2;             

const unsigned
   items_por_prod = num_items / np, 
   items_por_cons = num_items / nc; 
unsigned producidos_por_hebra[np] = {0};
unsigned cont_prod[num_items] = {0}; 
unsigned cont_cons[num_items] = {0}; 

int vectorr[tam_vec];                 
int primera_libre = 0;               
int primera_ocupada = 0;             

Semaphore libres(tam_vec);           
Semaphore ocupadas(0);               
Semaphore mutex_vectorr(1);           

//**********************************************************************
// Funciones auxiliares
//----------------------------------------------------------------------

unsigned producir_dato(unsigned num_hebra)
{

   unsigned inicio = num_hebra * items_por_prod;  
   unsigned producido = inicio + producidos_por_hebra[num_hebra];

   assert(producidos_por_hebra[num_hebra] < items_por_prod);

   this_thread::sleep_for(chrono::milliseconds(aleatorio<20, 100>()));
   producidos_por_hebra[num_hebra]++;
   cont_prod[producido]++;

   cout << "Productor " << num_hebra << " produjo: " << producido << endl << flush;
   return producido;
}
//----------------------------------------------------------------------

void consumir_dato(unsigned dato, unsigned num_hebra)
{
   assert(dato < num_items);
   cont_cons[dato]++;
   this_thread::sleep_for(chrono::milliseconds(aleatorio<20, 100>()));

   cout << "                  Consumidor " << num_hebra << " consumió: " << dato << endl;
}

//----------------------------------------------------------------------

void test_contadores()
{
   bool ok = true;
   cout << "Comprobando contadores ....";
   for (unsigned i = 0; i < num_items; i++)
   {
      if (cont_prod[i] != 1)
      {
         cout << "Error: valor " << i << " producido " << cont_prod[i] << " veces." << endl;
         ok = false;
      }
      if (cont_cons[i] != 1)
      {
         cout << "Error: valor " << i << " consumido " << cont_cons[i] << " veces" << endl;
         ok = false;
      }
   }
   if (ok)
      cout << endl << flush << "Solución (aparentemente) correcta." << endl << flush;
}

//----------------------------------------------------------------------

void funcion_hebra_productora(unsigned num_hebra)
{
   for (unsigned i = 0; i < items_por_prod; i++)
   {
      int dato = producir_dato(num_hebra);

      sem_wait(libres);              
      sem_wait(mutex_vectorr);        

      vectorr[primera_libre] = dato;  
      primera_libre = (primera_libre + 1) % tam_vec;

      sem_signal(mutex_vectorr);      
      sem_signal(ocupadas);          
   }
}

//----------------------------------------------------------------------

void funcion_hebra_consumidora(unsigned num_hebra)
{
   for (unsigned i = 0; i < items_por_cons; i++)
   {
      sem_wait(ocupadas);            
      sem_wait(mutex_vectorr);        

      int dato = vectorr[primera_ocupada]; 
      primera_ocupada = (primera_ocupada + 1) % tam_vec;

      sem_signal(mutex_vectorr);      
      sem_signal(libres);           
      consumir_dato(dato, num_hebra);
   }
}

//----------------------------------------------------------------------

int main()
{
   cout << "-----------------------------------------------------------------" << endl
        << "Problema de los productores-consumidores (solución Multi)." << endl
        << "------------------------------------------------------------------" << endl
        << flush;

   vector<thread> productores(np), consumidores(nc);

   
   for (unsigned i = 0; i < np; i++)
      productores[i] = thread(funcion_hebra_productora, i);

   
   for (unsigned i = 0; i < nc; i++)
      consumidores[i] = thread(funcion_hebra_consumidora, i);

  
   for (unsigned i = 0; i < np; i++)
      productores[i].join();

   for (unsigned i = 0; i < nc; i++)
      consumidores[i].join();

 
   test_contadores();

   cout<<"fin"<<endl;
}