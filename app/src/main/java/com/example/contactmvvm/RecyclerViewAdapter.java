package com.example.contactmvvm;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;




public class RecyclerViewAdapter extends RecyclerView.Adapter<RecyclerViewAdapter.ViewHolder> {

  public interface OnContactClickListener{
        void onDeleteClick(String contactName);
    }

    Context context;
    ArrayList<ContactModel> contactList;
    private OnContactClickListener listener;

    public RecyclerViewAdapter(Context context ,ArrayList<ContactModel> contactList,OnContactClickListener listener){
        this.context = context;
        this.contactList = contactList;
        this.listener = listener;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
      View view =   LayoutInflater.from(context).inflate(R.layout.contact_item,parent,false);
        ViewHolder viewHolder = new ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.tvName.setText(contactList.get(position).getName());
        holder.tvNumber.setText(contactList.get(position).getPhoneNumber());
        holder.btnDelete.setOnClickListener(v -> {
            String name = contactList.get(position).getName();
            listener.onDeleteClick(name);
        });

    }

    @Override
    public int getItemCount() {

        return contactList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder{

        TextView tvName,tvNumber;
        ImageButton btnDelete;
        public ViewHolder(@NonNull View itemView) {

            super(itemView);
            tvName = itemView.findViewById(R.id.tv_name);
            tvNumber = itemView.findViewById(R.id.tv_number);
            btnDelete = itemView.findViewById(R.id.btn_delete);
        }
    }
    public void updateContacts(ArrayList<ContactModel> newContacts){
        this.contactList = newContacts;
        notifyDataSetChanged();
    }

}
